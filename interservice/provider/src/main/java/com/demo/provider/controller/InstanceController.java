package com.demo.provider.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
public class InstanceController {
    @Value("${server.port}")
    private String port;

    private final String instanceID = UUID.randomUUID().toString();

    @GetMapping("/instance-info")
    public String getINstanceInfo()
    {
        System.out.println("Request received at instance running on port = "+ port);
        return "Instance served by Port = "+ port+ ". Instance ID = "+instanceID;
    }
}
