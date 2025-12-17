package com.wise.apiproxy.entity;

import jakarta.persistence.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name="WISE_MEMBER_CUSTOMER_ACCOUNT_INFO")
@NamedQuery(name="WiseMemberCustomerAccountInfo.findAll", query="SELECT u FROM WiseMemberCustomerAccountInfo u")
public class WiseMemberCustomerAccountInfo implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long id;
    @Column(name="MEMBER_ID")
    private String memberID;
    @Column(name="FULL_NAME")
    private String fullName;
    @Column(name="SAVING_BALANCE")
    private BigDecimal savingBalance;
    @Column(name="LOAN_BALANCE")
    private BigDecimal loanBalance;
    @Column(name="SHARE_BALANCE")
    private BigDecimal shareBalance;
    @Column(name="AMOUNT_DUE")
    private BigDecimal amountDue;
    @Lob
    private byte[] response;
    @Temporal(TemporalType.DATE)
    @Column(name="INSERTION_DATE")
    private Date insertionDate;
    private String event;
    private String authstat;
    @Column(name="EXT_REF")
    private String extRef;
    private String notificationstatus;

      @Column(name="OFFSET_ACCOUNT")
    private String offsetAccount;

    private String status;

    @Column(name="TXN_ACCOUNT")
    private String txnAccount;

    @Column(name="TXN_AMOUNT")
    private BigDecimal txnAmount;

    @Temporal(TemporalType.DATE)
    @Column(name="TXN_DATE")
    private Date txnDate;

    @Column(name="TXN_REF")
    private String txnRef;
    public WiseMemberCustomerAccountInfo() {
    }
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getMemberID() {
        return memberID;
    }

    public void setMemberID(String memberID) {
        this.memberID = memberID;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public BigDecimal getSavingBalance() {
        return savingBalance;
    }

    public void setSavingBalance(BigDecimal savingBalance) {
        this.savingBalance = savingBalance;
    }

    public BigDecimal getLoanBalance() {
        return loanBalance;
    }

    public void setLoanBalance(BigDecimal loanBalance) {
        this.loanBalance = loanBalance;
    }

    public BigDecimal getShareBalance() {
        return shareBalance;
    }

    public void setShareBalance(BigDecimal shareBalance) {
        this.shareBalance = shareBalance;
    }

    public BigDecimal getAmountDue() {
        return amountDue;
    }

    public void setAmountDue(BigDecimal amountDue) {
        this.amountDue = amountDue;
    }

    public byte[] getResponse() {
        return response;
    }

    public void setResponse(byte[] response) {
        this.response = response;
    }

    public Date getInsertionDate() {
        return insertionDate;
    }

    public void setInsertionDate(Date insertionDate) {
        this.insertionDate = insertionDate;
    }

    public String getEvent() {
        return event;
    }

    public void setEvent(String event) {
        this.event = event;
    }

    public String getAuthstat() {
        return authstat;
    }

    public void setAuthstat(String authstat) {
        this.authstat = authstat;
    }

    public String getExtRef() {
        return extRef;
    }

    public void setExtRef(String extRef) {
        this.extRef = extRef;
    }

    public String getNotificationstatus() {
        return notificationstatus;
    }

    public void setNotificationstatus(String notificationstatus) {
        this.notificationstatus = notificationstatus;
    }

    public String getOffsetAccount() {
        return offsetAccount;
    }

    public void setOffsetAccount(String offsetAccount) {
        this.offsetAccount = offsetAccount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTxnAccount() {
        return txnAccount;
    }

    public void setTxnAccount(String txnAccount) {
        this.txnAccount = txnAccount;
    }

    public BigDecimal getTxnAmount() {
        return txnAmount;
    }

    public void setTxnAmount(BigDecimal txnAmount) {
        this.txnAmount = txnAmount;
    }

    public Date getTxnDate() {
        return txnDate;
    }

    public void setTxnDate(Date txnDate) {
        this.txnDate = txnDate;
    }

    public String getTxnRef() {
        return txnRef;
    }

    public void setTxnRef(String txnRef) {
        this.txnRef = txnRef;
    }
}
