package com.example.ee.core.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class Product implements Serializable {
    private int id;
    private String name;
    private String imageUrl;
    private String description;
    private double startBid;
    private String endTime;
    private double maxBid;

    private final List<BidPlacedEvent> bidPlacedEvents = new ArrayList<>();

    public Product(int id, String name, String imageUrl, String description, double currentBid, String endTime) {
        this.id = id;
        this.name = name;
        this.imageUrl = imageUrl;
        this.description = description;
        this.startBid = currentBid;
        this.endTime = endTime;
        this.maxBid = startBid;
    }

    public synchronized List<BidPlacedEvent> getBidPlacedEvents() {
        return bidPlacedEvents;
    }

    public synchronized void addBid(BidPlacedEvent event) {
        bidPlacedEvents.add(event);
        if (event.getAmount() > maxBid) {
            maxBid = event.getAmount(); // update maxBid correctly
        }
    }


    public synchronized double getMaxBid() {
        return maxBid;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public double getCurrentBid() {
        return startBid;
    }

    public void setCurrentBid(double currentBid) {
        this.startBid = currentBid;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }
}
