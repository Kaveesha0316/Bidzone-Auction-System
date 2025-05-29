package com.example.ee.core.remote;

import jakarta.ejb.Remote;

@Remote
public interface RemoteBidService {
     default void placeBid(Integer itemId, Integer bidder, Double amount){};
}
