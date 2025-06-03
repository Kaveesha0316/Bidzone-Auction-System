package com.example.ee.ejb.bean;

import com.example.ee.core.model.BidPlacedEvent;
import com.example.ee.core.model.Product;
import com.example.ee.core.model.User;
import com.example.ee.core.remote.RemoteBidService;
import com.example.ee.core.remote.RemoteDataStorage;
import jakarta.annotation.Resource;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.jms.ConnectionFactory;
import jakarta.jms.JMSContext;
import jakarta.jms.Topic;

import javax.xml.crypto.Data;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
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
        User user = remoteDataStorage.getUserById(bidder);
        ArrayList<BidPlacedEvent> bidPlacedEventArrayList = (ArrayList<BidPlacedEvent>) product.getBidPlacedEvents();

        synchronized (product) {
            Boolean isequal = false;

            if (product == null) {
                System.out.println("Product not found");
                return;
            }

            if (bidPlacedEventArrayList != null) {
                Double highest = 0.0;
                for (BidPlacedEvent bid : bidPlacedEventArrayList) {
                    if (bid.getAmount() > highest) {
                        highest = bid.getAmount();

                    }
                }

                if (amount > highest) {
                    product.setMaxBid(amount);
                    System.out.println("high amount " + amount);
                    isequal = true;
                } else {
                    System.out.println("low amount " + highest);
                }
            }else {
                if (amount > product.getMaxBid()) {
                    product.setMaxBid(amount);
                    isequal = true;
                }
            }

            if (isequal) {


                if (product.getMaxBid() == amount) {
                    SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss yyyy-MM-dd");
                    String formattedDate = sdf.format(new Date());
                    BidPlacedEvent event = new BidPlacedEvent(itemId, bidder, amount, formattedDate);
                    bidPlacedEventArrayList.add(event);

                    remoteDataStorage.replaceProducts(product);

                    System.out.println("📈 Total bids now: " + product.getBidPlacedEvents().size());

                    try (JMSContext context = connectionFactory.createContext()) {
                        context.createProducer().send(bidTopic, event);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    System.out.println("✅ Bid accepted: " + amount + " by " + bidder);
                }
            }
        }




    }



}
