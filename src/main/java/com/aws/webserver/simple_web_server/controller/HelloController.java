package com.aws.webserver.simple_web_server.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.InetAddress;
import java.net.UnknownHostException;

@RestController
@RequestMapping("/hello")
public class HelloController {
    private static final Logger log = LoggerFactory.getLogger(HelloController.class);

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

        log.info("Server IPv4: " + ipv4);
        log.info("Server IPv6: " + ipv6);

        return "Hello from web server\n";
    }
}
