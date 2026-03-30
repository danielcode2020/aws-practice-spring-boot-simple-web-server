package com.aws.webserver.simple_web_server.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.InetAddress;
import java.net.UnknownHostException;

@RestController
@RequestMapping("/hello")
public class HelloController {

    @GetMapping
    public String hello(){
        InetAddress inetAddress;
        try {
            inetAddress = InetAddress.getLocalHost();
        } catch (UnknownHostException e) {
            throw new RuntimeException("Unable to get inetAddress : ", e);
        }
        String ipv4 = inetAddress.getHostAddress();
        String ipv6 = inetAddress.getHostName();

        return String.format("Hello from web server IPv4 : %s Ipv6 : %s %n",ipv4, ipv6);
    }
}
