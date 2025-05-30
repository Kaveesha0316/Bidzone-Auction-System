package com.example.ee.ejb.bean;

import com.example.ee.core.model.AutoBidConfiger;
import com.example.ee.core.model.BidPlacedEvent;
import com.example.ee.core.model.Product;
import com.example.ee.core.model.Validate;
import com.example.ee.core.remote.RemoteBidService;
import com.example.ee.core.remote.RemoteDataStorage;
import com.example.ee.core.websocket.BidBroadcaster;
import jakarta.ejb.ActivationConfigProperty;
import jakarta.ejb.EJB;
import jakarta.ejb.MessageDriven;
import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;
import jakarta.jms.ObjectMessage;

import java.util.List;
import java.util.stream.Collectors;

@MessageDriven(activationConfig = {
        @ActivationConfigProperty(propertyName = "destinationLookup", propertyValue = "jms/MyTopic"),
        @ActivationConfigProperty(propertyName = "destinationType", propertyValue = "jakarta.jms.Topic")
})
public class BidNotificationBean implements MessageListener {
    @EJB
    RemoteDataStorage remoteDataStorage;

    @EJB
    RemoteBidService remoteBidService;

    @Override
    public void onMessage(Message message) {
        try {
            if (message instanceof ObjectMessage) {
                BidPlacedEvent event = (BidPlacedEvent) ((ObjectMessage) message).getObject();
                int userId = event.getBidder();
                String messageJson = convertSingleEventToJson(event); // Use your preferred JSON library
                System.out.println("messageJson: " + messageJson);
                BidBroadcaster.broadcast(messageJson);

                // Get full list of bids for this product and send as a list
                Product product = remoteDataStorage.getProductById(event.getItemId());
                List<BidPlacedEvent> eventList = product.getBidPlacedEvents();

                String listJson = convertEventListToJson(eventList);
                BidBroadcaster.broadcast(listJson); // send list

                // Evaluate auto-bid for this product
                List<AutoBidConfiger> autoBidders = remoteDataStorage.getAutoBiddersConfigerForProduct(event.getItemId());

                for (AutoBidConfiger config : Validate.sortBidConfigs(autoBidders)) {
                    if (userId == config.getUserId()) continue; // skip self
                    System.out.println("bidder "+event.getBidder()+ " user "+config.getUserId());
                    double nextBid = event.getAmount() + 10;

                    if (nextBid <= config.getMaxBid()) {
                        remoteBidService.placeBid(event.getItemId(), config.getUserId(), nextBid);
                        break; // only allow one auto-bid at a time (chain reaction via JMS)
                    }
                }

            }
        } catch (JMSException e) {
            e.printStackTrace();
        }
    }

    private String convertSingleEventToJson(BidPlacedEvent event) {
        return String.format(
                "{\"type\":\"single\", \"data\":{\"itemId\":%d, \"bidder\":%d, \"amount\":%.2f}}",
                event.getItemId(), event.getBidder(), event.getAmount()
        );
    }
    private String convertEventListToJson(List<BidPlacedEvent> eventList) {
        String eventsJsonArray = eventList.stream()
                .map(event -> String.format(
                        "{\"itemId\":%d, \"bidder\":%d, \"amount\":%.2f}",
                        event.getItemId(), event.getBidder(), event.getAmount()))
                .collect(Collectors.joining(", "));

        return String.format("{\"type\":\"list\", \"data\":[%s]}", eventsJsonArray);
    }


}
