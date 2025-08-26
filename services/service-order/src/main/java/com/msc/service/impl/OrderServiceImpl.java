package com.msc.service.impl;

import com.msc.config.OrderConfig;
import com.msc.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class OrderServiceImpl implements OrderService {

    @Override
    public int generateOrder() {
        Random random = new Random();
        return random.nextInt();
    }

    @Override
    public OrderConfig getOrderConfig() {
        return null;
    }
}
