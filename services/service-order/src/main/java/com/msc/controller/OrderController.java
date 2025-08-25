package com.msc.controller;

import com.msc.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orderService")
public class OrderController {

    @Autowired
    OrderService orderService;

    @GetMapping("/getOrder")
    public int getOrder(){
        return orderService.generateOrder();
    }
}
