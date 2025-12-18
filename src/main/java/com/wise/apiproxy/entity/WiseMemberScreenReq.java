package com.wise.apiproxy.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "WISE_MEMBER_SCREEN_REQ",schema = "FCUBSLIVE")
public class WiseMemberScreenReq {

    @Id
    @Column(name = "EXTREF", length = 300, nullable = false)
    private String extref;   // Primary Key

    @Column(name = "MEMBERID", length = 150)
    private String memberId;

    @Column(name = "FULLNAME", length = 150)
    private String fullName;

    @Column(name = "SAVINGBALANCE")
    private BigDecimal savingBalance;

    @Column(name = "LOANBALANCE")
    private BigDecimal loanBalance;

    @Column(name = "SHAREBALANCE")
    private BigDecimal shareBalance;

    @Column(name = "AMOUNTDUE")
    private BigDecimal amountDue;

    @Column(name = "NARRATION", length = 150)
    private String narration;

    @Column(name = "RECEIVED", length = 300)
    private String received;

    @Column(name = "AUTHSTAT", length = 30)
    private String authstat;

    @Column(name = "AUTH_STAT", length = 50)
    private String authStatFlag;
    @Column(name = "NOTIFICATIONSTAT") // <-- DB column: notificationstat
    private String notificationStat;

    @Column(name = "EVENT", length = 30)
    private String event;

    @Lob
    @Column(name = "FTRESPONSE")
    private String ftResponse;

    @Column(name = "INSTM")
    private LocalDate instm;

    @Column(name = "BRANCHDATE")
    private LocalDate branchDate;

    @Column(name = "ID")
    private Long id;

    @Column(name = "TRN_REF_NO", length = 50)
    private String trnRefNo;

    @Column(name = "TXNDATE")
    private LocalDate txnDate;

    @Column(name = "MAKER_ID", length = 50)
    private String makerId;

    @Column(name = "MAKER_DT_STAMP")
    private LocalDateTime makerDtStamp;

    @Column(name = "CHECKER_ID", length = 50)
    private String checkerId;

    @Column(name = "CHECKER_DT_STAMP")
    private LocalDateTime checkerDtStamp;

    @Column(name = "MOD_NO", length = 50)
    private String modNo;

    @Column(name = "RECORD_STAT", length = 50)
    private String recordStat;



    @Column(name = "ONCE_AUTH", length = 50)
    private String onceAuth;

    @Column(name = "TXNACCOUNT", length = 50)
    private String txnAccount;

    @Column(name = "OFFSETACCOUNT", length = 50)
    private String offsetAccount;

    @Column(name = "PRODUCT", length = 50)
    private String product;

    @Column(name = "TXNACCOUNTDESCRIPTION", length = 100)
    private String txnAccountDescription;

    @Column(name = "TRANSACTIONBRANCH", length = 10)
    private String transactionBranch;

    @Column(name = "TRANSACTIONCURRENCY", length = 10)
    private String transactionCurrency;

    @Column(name = "OFFSETACCOUNTDESCRIPTION", length = 100)
    private String offsetAccountDescription;

    @Column(name = "OFFSETCURRENCY", length = 100)
    private String offsetCurrency;

    @Column(name = "OFFSETBRANCH", length = 10)
    private String offsetBranch;

    @Column(name = "EXCH_RATE")
    private BigDecimal exchRate;

    @Column(name = "BRANCH", length = 100)
    private String branch;

    @Column(name = "TXNAMOUNT")
    private BigDecimal txnAmount;

    @Column(name = "OFFSETAMOUNT")
    private BigDecimal offsetAmount;

}

