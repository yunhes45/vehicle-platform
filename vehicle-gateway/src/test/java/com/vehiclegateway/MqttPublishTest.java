package com.vehiclegateway;

import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.junit.jupiter.api.Test;

public class MqttPublishTest {

    @Test
    public void publishTest() throws Exception {
        MqttClient client = new MqttClient(
                "tcp://localhost:1883",
                "test-publisher-001"
        );
        client.connect();

        String payload = """
        {
            "vehicleId": "CAR001",
            "timestamp": "2026-07-02T13:00:00",
            "speed": 100.0,
            "latitude": 37.5665,
            "longitude": 126.9780,
            "status": "DRIVING",
            "fuelLevel": 80
        }
        """;

        MqttMessage message = new MqttMessage();
        message.setPayload(payload.getBytes());

        client.publish("vehicle/CAR001/status", message);
        client.disconnect();

        System.out.println("발행 완료");

    }

}
