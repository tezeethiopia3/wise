package com.wise.apiproxy.wiseendpoint;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.wise.apiproxy.dao.MemberCustomerAccountInfoDao;
import com.wise.apiproxy.entity.WiseMemberCustomerAccountInfo;
import com.wise.apiproxy.model.*;
import com.wise.apiproxy.service.WiseService;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.math.BigDecimal;
@Component
public class WiseEndpointCall {

    private static final Logger logger = LoggerFactory.getLogger(WiseEndpointCall.class);

    @Value("${app.membersearchurl}")
    private String memberSearchUrl;
    @Value("${app.membernotifyurl}")
    private String membernotifyUrl;

    @Autowired
    private RestTemplate template;

    private HttpHeaders headers;
    private ObjectMapper mapper;

    @PostConstruct
    public void init() {
        headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        mapper.registerModule(new JavaTimeModule());
    }

    public MemberCustomerAccountResponse callRetrieveMember(String memberId) {

        String url = memberSearchUrl + memberId;
        logger.info("Calling Wise endpoint: {}", url);

        try {
            HttpEntity<Void> entity = new HttpEntity<>(headers);

            ResponseEntity<MemberCustomerAccountResponse> response =
                    template.exchange(url, HttpMethod.GET, entity, MemberCustomerAccountResponse.class);

            return response.getBody();
        }
        catch (HttpStatusCodeException ex) {
            logger.error("Wise API error: {} - {}", ex.getRawStatusCode(), ex.getResponseBodyAsString());

            try {
                return mapper.readValue(ex.getResponseBodyAsString(), MemberCustomerAccountResponse.class);
            } catch (Exception e2) {
                logger.error("Failed to parse Wise error JSON", e2);
                return null;
            }
        }
        catch (Exception ex) {
            logger.error("Unexpected error calling Wise", ex);
            return null;
        }
    }
    public Wisenotificationrequestresponse  EndpointNotifyBankPaymentCall(Wisenotificationrequest wisenotificationrequest)
    {
        String url=membernotifyUrl;
        String result=null;
        logger.info("Calling Wise endpoint for notification: {}", url);
        try {
            HttpEntity<Wisenotificationrequest> httpEntity = new HttpEntity<Wisenotificationrequest>(wisenotificationrequest, headers);
            ResponseEntity<String> wisenotificationrequestresponse = template.exchange(url, HttpMethod.POST, httpEntity, String.class);
            if(wisenotificationrequestresponse.getStatusCode().is2xxSuccessful()){
                return mapper.readValue(wisenotificationrequestresponse.getBody(),Wisenotificationrequestresponse.class);
            }
            logger.error("Wise non-success response: {}", wisenotificationrequestresponse.getBody());
            return null;


        }
        catch (HttpStatusCodeException ex) {
            logger.error("Wise API error: {} - {}", ex.getRawStatusCode(), ex.getResponseBodyAsString());

            try {
                return mapper.readValue(ex.getResponseBodyAsString(), Wisenotificationrequestresponse.class);
            } catch (Exception e2) {
                logger.error("Failed to parse Wise error JSON", e2);
                return null;
            }
        }
        catch (Exception ex) {
            logger.error("Unexpected error calling Wise", ex);
            return null;
        }
    }
}
