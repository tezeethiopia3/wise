package com.wise.apiproxy.model;

import com.fasterxml.jackson.annotation.*;
import java.time.OffsetDateTime;

public class Wisenotificationrequest {
    private String bankTransactionID;
    private OffsetDateTime bankTransactionDate;
    private String accountNumber;
    private long saving;
    private long loan;
    private long share;
    private String memberAccountNumber;
    private String narration;
    private String fullName;
    private long savingBalance;
    private long loanBalance;
    private long shareBalance;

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

    @JsonProperty("memberAccountNumber")
    public String getMemberAccountNumber() { return memberAccountNumber; }
    @JsonProperty("memberAccountNumber")
    public void setMemberAccountNumber(String value) { this.memberAccountNumber = value; }

    @JsonProperty("narration")
    public String getNarration() { return narration; }
    @JsonProperty("narration")
    public void setNarration(String value) { this.narration = value; }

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
}
