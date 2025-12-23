package com.Microservices.CanaryMS.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
public class ServiceController {

    @GetMapping("/hello")
    public String hello(){
        return "Hello from v1 running fantastically";
    }
}
