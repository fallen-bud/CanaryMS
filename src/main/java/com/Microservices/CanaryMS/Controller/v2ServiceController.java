package com.Microservices.CanaryMS.Controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class v2ServiceController {

    @GetMapping("/hello")
    public String hell0_v2(){

        if(Math.random() < 0.5){
            throw new RuntimeException("v2 failure");
        }
        return "Hearing from v2 service not well enough";
    }

}
