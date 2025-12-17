package com.wise.apiproxy.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;

public class Wisememberpaymentnotification {
    private String memberID;
    private String narration;
    private String bankTransactionID;
    private OffsetDateTime bankTransactionDate;
    private String accountNumber;
    private long saving;
    private long loan;
    private long share;

    @JsonProperty("memberID")
    public String getMemberID() { return memberID; }
    @JsonProperty("memberID")
    public void setMemberID(String value) { this.memberID = value; }

    @JsonProperty("narration")
    public String getNarration() { return narration; }
    @JsonProperty("narration")
    public void setNarration(String value) { this.narration = value; }

    @JsonProperty("bankTransactionId")
    public String getBankTransactionID() { return bankTransactionID; }
    @JsonProperty("bankTransactionId")
    public void setBankTransactionID(String value) { this.bankTransactionID = value; }

    @JsonProperty("bankTransactionDate")
    public OffsetDateTime getBankTransactionDate() { return bankTransactionDate; }
    @JsonProperty("bankTransactionDate")
    public void setBankTransactionDate(OffsetDateTime value) { this.bankTransactionDate = value; }

    @JsonProperty("accountNumber")
    public String getAccountNumber() { return accountNumber; }
    @JsonProperty("accountNumber")
    public void setAccountNumber(String value) { this.accountNumber = value; }

    @JsonProperty("saving")
    public long getSaving() { return saving; }
    @JsonProperty("saving")
    public void setSaving(long value) { this.saving = value; }

    @JsonProperty("loan")
    public long getLoan() { return loan; }
    @JsonProperty("loan")
    public void setLoan(long value) { this.loan = value; }

    @JsonProperty("share")
    public long getShare() { return share; }
    @JsonProperty("share")
    public void setShare(long value) { this.share = value; }
}
