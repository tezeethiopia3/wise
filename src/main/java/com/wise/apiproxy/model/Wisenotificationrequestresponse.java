package com.wise.apiproxy.model;

import com.fasterxml.jackson.annotation.*;

public class Wisenotificationrequestresponse {
    private boolean received;
    private String saccoTransactionID;

    @JsonProperty("received")
    public boolean getReceived() { return received; }
    @JsonProperty("received")
    public void setReceived(boolean value) { this.received = value; }

    @JsonProperty("saccoTransactionId")
    public String getSaccoTransactionID() { return saccoTransactionID; }
    @JsonProperty("saccoTransactionId")
    public void setSaccoTransactionID(String value) { this.saccoTransactionID = value; }
}
