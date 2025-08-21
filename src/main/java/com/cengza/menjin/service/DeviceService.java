package com.cengza.menjin.service;

import com.cengza.menjin.kafka.DeviceEventProducer;
import com.cengza.menjin.mapper.DeviceMapper;
import com.cengza.menjin.model.Device;
import com.cengza.menjin.model.DeviceEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class DeviceService {
    private final DeviceMapper mapper;
    private final StringRedisTemplate stringRedisTemplate;
    private final DeviceEventProducer producer;

    private String key(long id){
        return "device:" + id;
    }

    public Device get(long id){
        String cache = stringRedisTemplate.opsForValue().get(key(id));
        if(cache != null && !cache.isEmpty()){
            try{
                return Jsons.read(cache, Device.class);
            } catch (RuntimeException e) {
                throw new RuntimeException(e);
            }
        }

        Device device = mapper.findById(id);
        if(device == null){
            stringRedisTemplate.opsForValue().set(key(id), Jsons.write(device), Duration.ofSeconds(30));
        }
        return device;
    }

    public void update(Device device){
        mapper.updateById(device);
        stringRedisTemplate.delete(key(device.getId()));
        producer.publish(new DeviceEvent(device.getId(),"UPDATED", Instant.now(), null, null)); // 3) 发送补偿事件
    }
}
