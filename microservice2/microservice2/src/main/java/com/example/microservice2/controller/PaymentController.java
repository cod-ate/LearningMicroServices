package com.example.microservice2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
//import com.example.microservice2.bean.AppConfig;

@RestController
@RequestMapping("/payment")
public class PaymentController
{
    @Autowired
    public RestTemplate restTemplate;

    @PostMapping("/pay")
    public String payment()
    {
        String msg= restTemplate.getForObject("http://notify-service/notify/send", String.class);
        return "Payment Done --> "+msg;
    }
}
