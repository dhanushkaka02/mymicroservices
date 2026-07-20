package com.example.service1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/service1")
public class Mycontroller {
    @GetMapping("/")
    public String getMessage() {
        return "Hello from Service-1";
    }
    @GetMapping("/message")
    public String getMessageFromService1() {
        return "Hello World";
    }
}
