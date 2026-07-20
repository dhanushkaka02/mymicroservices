package com.example.service2.controller;

import com.example.service2.fiegn.MyFiegn;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/service2")
public class Service2Controller {

    @Autowired
    MyFiegn myFiegn;

    @GetMapping("/message")
    public String getMessage() {
        String message = myFiegn.getMessageFromService1();
        System.out.println(message);
        return "Hello from Service-2";
    }
}