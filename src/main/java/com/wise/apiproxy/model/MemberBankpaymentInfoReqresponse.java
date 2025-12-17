package com.wise.apiproxy.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MemberBankpaymentInfoReqresponse {
    private boolean success;
    private String message;

    @JsonProperty("success")
    public boolean getSuccess() { return success; }
    @JsonProperty("success")
    public void setSuccess(boolean value) { this.success = value; }

    @JsonProperty("message")
    public String getMessage() { return message; }
    @JsonProperty("message")
    public void setMessage(String value) { this.message = value; }
}
