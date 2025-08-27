package com.msc.service;

import com.msc.properties.OrderProperties;

public interface OrderService {
    int generateOrder();
    OrderProperties getOrderConfig();
}
