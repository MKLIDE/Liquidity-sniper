package com.sniper.service;

import com.azure.messaging.eventhubs.*;
import org.springframework.stereotype.Service;

@Service
public class AzureEventHubService {

    private final EventHubProducerClient producer;

    public AzureEventHubService() {
        String connectionString = System.getenv("EVENT_HUB_CONN");
        String eventHubName = "tick-data";
        if (connectionString != null && !connectionString.isBlank()) {
            producer = new EventHubClientBuilder()
                    .connectionString(connectionString, eventHubName)
                    .buildProducerClient();
        } else {
            producer = null;
        }
    }

    public void send(String message) {
        if (producer == null) {
            System.out.println("💤 Skipping Event Hub send (not connected): " + message);
            return;
        }
        try {
            EventDataBatch batch = producer.createBatch();
            batch.tryAdd(new EventData(message));
            producer.send(batch);
            System.out.println("EventHub Sent: " + message);
        } catch (Exception e) {
            System.err.println("EventHub error: " + e.getMessage());
        }
    }
}