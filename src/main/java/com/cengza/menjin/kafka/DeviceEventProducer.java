package com.cengza.menjin.kafka;

import com.cengza.menjin.model.DeviceEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DeviceEventProducer {
    private final KafkaTemplate<String, DeviceEvent> kafkaTemplate;
    public void publish(DeviceEvent deviceEvent) {
        kafkaTemplate.send("device-events", String.valueOf(deviceEvent.deviceId()), deviceEvent);
    }
}
