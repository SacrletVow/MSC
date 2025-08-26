package com.msc.service;

import com.msc.config.OrderConfig;
import org.springframework.stereotype.Service;

public interface OrderService {
    int generateOrder();
    OrderConfig getOrderConfig();
}
