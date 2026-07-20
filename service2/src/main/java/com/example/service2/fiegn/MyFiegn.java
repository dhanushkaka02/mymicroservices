package com.example.service2.fiegn;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient("SERVICE1")
public interface MyFiegn {
    @GetMapping("/api/service1/message")
    String getMessageFromService1();
}
