package com.wise.apiproxy.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MemberCustomerAccountResponse {
    private boolean received;
    private SaccoTransactionIDResponse saccoTransactionID;

    @JsonProperty("received")
    public boolean getReceived() { return received; }
    @JsonProperty("received")
    public void setReceived(boolean value) { this.received = value; }

    @JsonProperty("saccoTransactionId")
    public SaccoTransactionIDResponse getSaccoTransactionID() { return saccoTransactionID; }
    @JsonProperty("saccoTransactionId")
    public void setSaccoTransactionID(SaccoTransactionIDResponse value) { this.saccoTransactionID = value; }
}
