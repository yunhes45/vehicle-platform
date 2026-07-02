package com.vehiclegateway.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vehiclegateway.dto.VehicleDataDto;
import lombok.RequiredArgsConstructor;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.mqtt.support.MqttHeaders;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class VehicleMessageHandler {

    private final ObjectMapper objectMapper;

    @ServiceActivator(inputChannel = "mqttInputChannel")
    public void handleMessage(Message<?> message) {
        try {
            String topic = (String) message.getHeaders()
                    .get(MqttHeaders.RECEIVED_TOPIC);
            String payload = (String) message.getPayload();

            // parse
            VehicleDataDto dto = objectMapper.readValue(
                    payload, VehicleDataDto.class
            );

            if (dto.getVehicleId() == null || dto.getVehicleId().isEmpty()) {
                System.out.println("Invalid Data: vehicleId is not foune");
                return;
            }

            System.out.println("차량 ID: " + dto.getVehicleId());
            System.out.println("속도: " + dto.getSpeed());
            System.out.println("위치: " + dto.getLatitude() + ", " + dto.getLongitude());
            System.out.println("상태: " + dto.getStatus());
        } catch (Exception e) {
            System.out.println("Parsing Error: " + e.getMessage());
        }

    }
}
