package com.example.ee.ejb.bean;

import com.example.ee.core.model.BidPlacedEvent;
import com.example.ee.core.model.Product;
import com.example.ee.core.remote.RemoteBidService;
import com.example.ee.core.remote.RemoteDataStorage;
import jakarta.annotation.Resource;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.jms.ConnectionFactory;
import jakarta.jms.JMSContext;
import jakarta.jms.Topic;

import java.util.ArrayList;
import java.util.List;

@Stateless
public class BidServiceBean implements RemoteBidService {

    @EJB
    RemoteDataStorage remoteDataStorage;

    @Resource(lookup = "jms/MyConnectionFactory")
    private ConnectionFactory connectionFactory;

    @Resource(lookup = "jms/MyTopic")
    private Topic bidTopic;

    @Override
    public void placeBid(Integer itemId, Integer bidder, Double amount) {
        Product product = remoteDataStorage.getProductById(itemId);
        if (product == null) {
            System.out.println("Product not found");
            return;
        }
        if (product != null) {
            System.out.println("Bid history for product: " + product.getName());
            System.out.println("size: " + product.getBidPlacedEvents().size());

            for (BidPlacedEvent event : product.getBidPlacedEvents()) {
                System.out.println("Bidder: " + event.getBidder() +
                        ", Amount: " + event.getAmount());
            }
        } else {
            System.out.println("Product not found.");
        }

        double currentMax = product.getMaxBid();
        if (amount <= currentMax) {
            System.out.println("Bid rejected: " + amount + " <= " + currentMax);
            return;
        }

        System.out.println("💡 Existing max bid: " + product.getMaxBid());
        System.out.println("📥 New bid: " + amount);

        BidPlacedEvent event = new BidPlacedEvent(itemId, bidder, amount);
        product.addBid(event); // this updates bid list AND max bid

        System.out.println("✅ Bid accepted! New max bid: " + product.getMaxBid());
        System.out.println("📈 Total bids now: " + product.getBidPlacedEvents().size());

        try (JMSContext context = connectionFactory.createContext()) {
            context.createProducer().send(bidTopic, event);
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("✅ Bid accepted: " + amount + " by " + bidder);
    }



}
