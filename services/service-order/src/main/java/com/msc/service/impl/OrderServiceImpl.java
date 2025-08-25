package com.msc.service.impl;

import com.msc.service.OrderService;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class OrderServiceImpl implements OrderService {
    @Override
    public int generateOrder() {
        Random random = new Random();
        return random.nextInt();
    }
}
