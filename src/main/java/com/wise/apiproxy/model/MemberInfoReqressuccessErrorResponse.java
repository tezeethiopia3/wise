package com.wise.apiproxy.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MemberInfoReqressuccessErrorResponse {
    private boolean success;
    private String error;

    @JsonProperty("success")
    public boolean getSuccess() { return success; }
    @JsonProperty("success")
    public void setSuccess(boolean value) { this.success = value; }

    @JsonProperty("error")
    public String getError() { return error; }
    @JsonProperty("error")
    public void setError(String value) { this.error = value; }
}
