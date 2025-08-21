package com.cengza.menjin.kafka;

import com.cengza.menjin.model.DeviceEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class DeviceEventConsumers {

    @KafkaListener(topics = "device-events", groupId = "attendance")
    public void attendance(DeviceEvent deviceEvent) {
        log.info("attendance: {}", deviceEvent);
    }

    @KafkaListener(topics = "device-events", groupId = "alerts")
    public void alerts(DeviceEvent deviceEvent) {
        if ("ENTRY_DENY".equals(deviceEvent.action())) log.warn("[alert] {}", deviceEvent);
    }
}
