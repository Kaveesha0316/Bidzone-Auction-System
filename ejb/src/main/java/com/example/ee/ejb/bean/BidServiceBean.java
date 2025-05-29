package com.example.ee.ejb.bean;

import com.example.ee.core.model.BidPlacedEvent;
import com.example.ee.core.remote.RemoteBidService;
import jakarta.annotation.Resource;
import jakarta.ejb.Stateless;
import jakarta.jms.ConnectionFactory;
import jakarta.jms.JMSContext;
import jakarta.jms.Topic;

@Stateless
public class BidServiceBean implements RemoteBidService {


    @Resource(lookup = "jms/MyConnectionFactory")
    private ConnectionFactory connectionFactory;

    @Resource(lookup = "jms/MyTopic")
    private Topic bidTopic;

    @Override
    public void placeBid(Integer itemId, Integer bidder, Double amount) {
        System.out.println("Place bid: " + bidder+itemId+", amount: "+amount);

        try (
            JMSContext context = connectionFactory.createContext()) {
            BidPlacedEvent event = new BidPlacedEvent(itemId, bidder, amount);
            context.createProducer().send(bidTopic, event);
        }catch (Exception e) {
            e.printStackTrace();
        }
    }


}
