package com.example.ee.core.model;

import java.io.Serializable;
import java.util.Date;

public class BidPlacedEvent implements Serializable {
    private Integer itemId;
    private Integer bidder;
    private Double amount;
    private String placedData;

    public BidPlacedEvent(Integer itemId, Integer bidder, Double amount, String placedData) {
        this.itemId = itemId;
        this.bidder = bidder;
        this.amount = amount;
        this.placedData = placedData;
    }

    public String getPlacedData() {
        return placedData;
    }

    public void setPlacedData(String placedData) {
        this.placedData = placedData;
    }

    public Integer getItemId() {
        return itemId;
    }

    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }

    public Integer getBidder() {
        return bidder;
    }

    public void setBidder(Integer bidder) {
        this.bidder = bidder;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}
