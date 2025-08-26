package com.msc.controller;

import com.alibaba.cloud.nacos.NacosConfigManager;
import com.alibaba.nacos.api.config.ConfigService;
import com.alibaba.nacos.api.config.annotation.NacosValue;
import com.alibaba.nacos.api.exception.NacosException;
import com.msc.config.OrderConfig;
import com.msc.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orderService")
public class OrderController {

    @Autowired
    OrderService orderService;

    @Autowired
    private NacosConfigManager nacosConfigManager;

    private String name;

    @GetMapping("/getOrder")
    public int getOrder(){
        return orderService.generateOrder();
    }

    @GetMapping("/getOrderConfig")
    public String getOrderConfig(){
        return orderService.getOrderConfig().toString();
    }

    @GetMapping("/applicationName")
    public String applicationName() throws NacosException {
        String config = nacosConfigManager.getConfigService()
                .getConfig("mscOrder-dev.yml", "DEFAULT_GROUP", 5000);
        System.out.println("从Nacos获取的配置: " + config);
        return config;
    }
}
