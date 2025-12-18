package com.wise.apiproxy.service;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.wise.apiproxy.dao.MemberCustomerAccountInfoDao;
import com.wise.apiproxy.dao.WiseMemberScreenReqDao;
import com.wise.apiproxy.dao.WisememberpaymentnotificationDao;
import com.wise.apiproxy.entity.WiseMemberCustomerAccountInfo;
import com.wise.apiproxy.entity.WiseMemberPayment;
import com.wise.apiproxy.entity.WiseMemberScreenReq;
import com.wise.apiproxy.model.*;
import com.wise.apiproxy.wiseendpoint.WiseEndpointCall;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.Date;
import java.util.List;
import java.util.Optional;


@Service
public class WiseService {

    private static final Logger logger = LoggerFactory.getLogger(WiseService.class);

    @Autowired
    private WiseEndpointCall wiseEndpointCall;
    @Autowired
    private ObjectMapper mapper;


    @Autowired
    private MemberCustomerAccountInfoDao memberInfoDao;
@Autowired
private WiseMemberScreenReqDao wiseMemberScreenReqDao;
    public WiseMemberCustomerAccountInfo retrieveAndSave(String memberId, String extref) {

        MemberCustomerAccountResponse resp = wiseEndpointCall.callRetrieveMember(memberId);

        if (resp == null || resp.getSaccoTransactionID() == null) {
            logger.warn("No data returned from Wise for member {}", memberId);
            return null;
        }

        WiseMemberCustomerAccountInfo entity = new WiseMemberCustomerAccountInfo();

        entity.setMemberID(resp.getSaccoTransactionID().getMemberID());
        entity.setFullName(resp.getSaccoTransactionID().getFullName());
        entity.setAmountDue(BigDecimal.valueOf(resp.getSaccoTransactionID().getAmountDue()));
        entity.setLoanBalance(BigDecimal.valueOf(resp.getSaccoTransactionID().getLoanBalance()));
        entity.setShareBalance(BigDecimal.valueOf(resp.getSaccoTransactionID().getShareBalance()));
        entity.setSavingBalance(BigDecimal.valueOf(resp.getSaccoTransactionID().getSavingBalance()));

        entity.setNotificationstatus("P");
        entity.setExtRef(extref);

        return memberInfoDao.saveAndFlush(entity);
    }
    public WiseMemberScreenReq getMemberDataByExternalRef(String extRef)
    {
        return  wiseMemberScreenReqDao.findById(extRef).orElse(null);

    }
    @Scheduled(fixedDelay = 60000, initialDelay = 3000)
    public void NotifyAndSave() throws InterruptedException, JsonProcessingException {
        logger.info("Schedule is running===");

        List<WiseMemberScreenReq> pendingList =
                wiseMemberScreenReqDao.findByNotificationstat("A", "P");

        for (WiseMemberScreenReq req : pendingList) {

            Wisenotificationrequest notify = new Wisenotificationrequest();


                      notify.setAccountNumber(req.getTxnAccount());
            notify.setBankTransactionDate(req.getTxnDate()
                    .atStartOfDay(ZoneId.of("Africa/Addis_Ababa"))
                    .toOffsetDateTime());
            notify.setNarration(req.getNarration());
            notify.setFullName(req.getFullName());
            notify.setBankTransactionID(req.getTrnRefNo());
            notify.setMemberAccountNumber(req.getMemberId());
            logger.info("req.getAuthstat()==="+req.getAuthstat());
            logger.info("req.getEvent()==="+req.getEvent());

            // Map account type
            switch (req.getEvent()) {
                case "Saving" -> {
                    notify.setSaving(req.getTxnAmount().longValue());
                    notify.setLoan(0);
                    notify.setShare(0);
                    logger.info("Inside Saving=========");
                }
                case "Loan" -> {
                    notify.setSaving(0);
                    notify.setLoan(req.getTxnAmount().longValue());
                    notify.setShare(0);
                    logger.info("Inside Loan=========");
                }
                case "Share" -> {
                    notify.setSaving(0);
                    notify.setLoan(0);
                    notify.setShare(req.getTxnAmount().longValue());
                    logger.info("Inside Share=========");
                }
            }

            // Retry logic (3 attempts)
            boolean success = false;
            int retry = 0;
            Wisenotificationrequestresponse resp = null;

            while (retry < 3 && !success) {
                logger.info("notify.getAccountNumber()=="+notify.getAccountNumber());
                logger.info("notify.getBankTransactionID()=="+notify.getBankTransactionID());
                logger.info("notify.getFullName()=="+notify.getFullName());
                logger.info("notify.getNarration()=="+notify.getNarration());
                logger.info("notify.getMemberAccountNumber()=="+notify.getMemberAccountNumber());
                logger.info("String.valueOf(notify.getSaving())=="+String.valueOf(notify.getSaving()));
                logger.info("String.valueOf(notify.getLoan())=="+String.valueOf(notify.getLoan()));
                logger.info("String.valueOf(notify.getShare())=="+String.valueOf(notify.getShare()));
                logger.info("String.valueOf(notify.getBankTransactionDate())=="+String.valueOf(notify.getBankTransactionDate()));

                 resp =
                        wiseEndpointCall.EndpointNotifyBankPaymentCall(notify);
                logger.info("resp=="+resp);

//                logger.info("resp.getSaccoTransactionID()=="+resp.getSaccoTransactionID());
//                logger.info("resp.getReceived()=="+resp.getReceived());
                if (resp != null && resp.getSaccoTransactionID() != null) {
                    success = true;
                } else {
                    retry++;
                    Thread.sleep(2000);
                }
            }

            // Update database
            if (success) {
                // SUCCESS = mark as Notified
                String json = mapper.writeValueAsString(resp);
                req.setFtResponse(json);
                req.setNotificationStat("Y");
            } else {
                // FAILURE = keep P (for retry next run)
                req.setNotificationStat("P");
            }

            wiseMemberScreenReqDao.saveAndFlush(req);
        }
    }

}
