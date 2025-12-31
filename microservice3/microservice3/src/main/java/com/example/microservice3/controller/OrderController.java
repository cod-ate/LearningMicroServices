package com.example.microservice3.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/order")
public class OrderController
{
    @Autowired
    private RestTemplate restTemplate;

    @PostMapping("/place")
    public String myOrder()
    {
        String result= restTemplate.postForObject("http://payment-service/payment/pay",null, String.class);
        return "Order Placed --> "+result;
    }
}
