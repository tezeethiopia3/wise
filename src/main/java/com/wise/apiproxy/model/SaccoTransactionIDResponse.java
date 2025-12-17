package com.wise.apiproxy.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SaccoTransactionIDResponse {
    private String memberID;
    private String fullName;
    private long savingBalance;
    private long loanBalance;
    private long shareBalance;
    private long amountDue;

    @JsonProperty("memberID")
    public String getMemberID() { return memberID; }
    @JsonProperty("memberID")
    public void setMemberID(String value) { this.memberID = value; }

    @JsonProperty("fullName")
    public String getFullName() { return fullName; }
    @JsonProperty("fullName")
    public void setFullName(String value) { this.fullName = value; }

    @JsonProperty("savingBalance")
    public long getSavingBalance() { return savingBalance; }
    @JsonProperty("savingBalance")
    public void setSavingBalance(long value) { this.savingBalance = value; }

    @JsonProperty("loanBalance")
    public long getLoanBalance() { return loanBalance; }
    @JsonProperty("loanBalance")
    public void setLoanBalance(long value) { this.loanBalance = value; }

    @JsonProperty("shareBalance")
    public long getShareBalance() { return shareBalance; }
    @JsonProperty("shareBalance")
    public void setShareBalance(long value) { this.shareBalance = value; }

    @JsonProperty("amountDue")
    public long getAmountDue() { return amountDue; }
    @JsonProperty("amountDue")
    public void setAmountDue(long value) { this.amountDue = value; }
}
