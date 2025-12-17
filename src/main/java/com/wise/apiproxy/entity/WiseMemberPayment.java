package com.wise.apiproxy.entity;

import jakarta.persistence.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name="WISE_MEMBER_PAYMENT")
@NamedQuery(name="WiseMemberPayment.findAll", query="SELECT u FROM WiseMemberPayment u")
public class WiseMemberPayment implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;

    @Column(name="MEMBER_ID")
    private String memberID;
    private String narration;
    @Column(name="ACCOUNT_NUMBER")
    private String accountNumber;

    private BigDecimal saving;
    private BigDecimal loan;
    @Column(name = "share_amount")
    private BigDecimal share;


    @Column(name="BANK_TRANSACTION_ID")
    private String bankTransactionId;



    @Temporal(TemporalType.DATE)
    private Date banktransactionDate;

    private String paidstatus;

    @Column(name="REFRENCE_NUMBER")
    private String refrenceNumber;

    private String status;

    private String succussstatus;

    public WiseMemberPayment() {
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

    public String getNarration() {
        return narration;
    }

    public void setNarration(String narration) {
        this.narration = narration;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public BigDecimal getSaving() {
        return saving;
    }

    public void setSaving(BigDecimal saving) {
        this.saving = saving;
    }

    public BigDecimal getLoan() {
        return loan;
    }

    public void setLoan(BigDecimal loan) {
        this.loan = loan;
    }

    public BigDecimal getShare() {
        return share;
    }

    public void setShare(BigDecimal share) {
        this.share = share;
    }

    public String getBankTransactionId() {
        return bankTransactionId;
    }

    public void setBankTransactionId(String bankTransactionId) {
        this.bankTransactionId = bankTransactionId;
    }

    public Date getBanktransactionDate() {
        return banktransactionDate;
    }

    public void setBanktransactionDate(Date banktransactionDate) {
        this.banktransactionDate = banktransactionDate;
    }

    public String getPaidstatus() {
        return paidstatus;
    }

    public void setPaidstatus(String paidstatus) {
        this.paidstatus = paidstatus;
    }

    public String getRefrenceNumber() {
        return refrenceNumber;
    }

    public void setRefrenceNumber(String refrenceNumber) {
        this.refrenceNumber = refrenceNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSuccussstatus() {
        return succussstatus;
    }

    public void setSuccussstatus(String succussstatus) {
        this.succussstatus = succussstatus;
    }
}

