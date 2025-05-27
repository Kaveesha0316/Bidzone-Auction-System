package com.example.ee.core.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

public class Product implements Serializable {
    private int id;
    private String name;
    private String imageUrl;
    private double currentBid;
    private Date endTime;

    public Product(int id, String name, String imageUrl, double currentBid, Date endTime) {
        this.id = id;
        this.name = name;
        this.imageUrl = imageUrl;
        this.currentBid = currentBid;
        this.endTime = endTime;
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
        return currentBid;
    }

    public void setCurrentBid(double currentBid) {
        this.currentBid = currentBid;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }
}
