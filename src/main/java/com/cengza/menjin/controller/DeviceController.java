package com.cengza.menjin.controller;

import com.cengza.menjin.model.Device;
import com.cengza.menjin.service.DeviceService;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/devices")
@RequiredArgsConstructor
public class DeviceController {
    private final DeviceService service;

    @GetMapping("/{id}")
    public Device get(@PathVariable long id){
        return service.get(id);
    }

    @PostMapping("/{id}/name")
    public String updateName(@PathVariable long id, @RequestParam @NotBlank String name){
        Device d = new Device();
        d.setId(id);
        d.setName(name);
        service.update(d);
        return "OK";
    }
}
