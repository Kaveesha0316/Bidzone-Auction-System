package com.example.ee.ejb.bean;

import com.example.ee.core.model.BidPlacedEvent;
import com.example.ee.core.websocket.BidBroadcaster;
import jakarta.ejb.ActivationConfigProperty;
import jakarta.ejb.MessageDriven;
import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;
import jakarta.jms.ObjectMessage;
@MessageDriven(activationConfig = {
        @ActivationConfigProperty(propertyName = "destinationLookup", propertyValue = "jms/MyTopic"),
        @ActivationConfigProperty(propertyName = "destinationType", propertyValue = "jakarta.jms.Topic")
})
public class BidNotificationBean implements MessageListener {

    @Override
    public void onMessage(Message message) {
        try {
            if (message instanceof ObjectMessage) {
                BidPlacedEvent event = (BidPlacedEvent) ((ObjectMessage) message).getObject();
                String messageJson = convertToJson(event); // Use your preferred JSON library
                System.out.println("messageJson: " + messageJson);
                BidBroadcaster.broadcast(messageJson);
            }
        } catch (JMSException e) {
            e.printStackTrace();
        }
    }

    private String convertToJson(BidPlacedEvent event) {
        return "{\"itemId\": \"" + event.getItemId() + "\", \"bidder\": \"" + event.getBidder() + "\", \"amount\": " + event.getAmount() + "}";
    }
}
