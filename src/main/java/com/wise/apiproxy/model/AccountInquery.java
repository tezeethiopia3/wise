package com.wise.apiproxy.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Date;

public class AccountInquery {
    private String memberID;
    private String branchcode;
    // @JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd'T'HH:mm:ss",
    // timezone="Europe/Berlin")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private Date datefromflex;
    // @JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd'T'HH:mm:ss",
    // timezone="Europe/Berlin")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private Date branchdate;
    private String txnref;
    private String exttxnref;
    @JsonProperty("memberID")
    public String getMemberID() { return memberID; }
    @JsonProperty("memberID")
    public void setMemberID(String value) { this.memberID = value; }

    public String getBranchcode() {
        return branchcode;
    }

    public void setBranchcode(String branchcode) {
        this.branchcode = branchcode;
    }

    public Date getDatefromflex() {
        return datefromflex;
    }

    public void setDatefromflex(Date datefromflex) {
        this.datefromflex = datefromflex;
    }

    public Date getBranchdate() {
        return branchdate;
    }

    public void setBranchdate(Date branchdate) {
        this.branchdate = branchdate;
    }

    public String getTxnref() {
        return txnref;
    }

    public void setTxnref(String txnref) {
        this.txnref = txnref;
    }

    public String getExttxnref() {
        return exttxnref;
    }

    public void setExttxnref(String exttxnref) {
        this.exttxnref = exttxnref;
    }
}
