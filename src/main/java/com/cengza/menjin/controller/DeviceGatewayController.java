package com.cengza.menjin.controller;

import com.cengza.menjin.kafka.DeviceEventProducer;
import com.cengza.menjin.model.DeviceEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class DeviceGatewayController {
    private final DeviceEventProducer producer;

    @PostMapping("/access")
    public String access(@RequestParam long deviceId,
                         @RequestParam String action,
                         @RequestParam(required = false) String userId){
        producer.publish(new DeviceEvent(deviceId, action, Instant.now(), userId, null));
        return "OK";
    }
}
