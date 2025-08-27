package com.msc.controller;

import com.alibaba.cloud.nacos.NacosConfigManager;
import com.alibaba.nacos.api.config.ConfigService;
import com.alibaba.nacos.api.exception.NacosException;
import com.msc.properties.OrderProperties;
import com.msc.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/orderService")
public class OrderController {

    @Autowired
    OrderService orderService;

    @Autowired
    OrderProperties orderProperties;

    @Autowired
    private NacosConfigManager nacosConfigManager;

    private String orderNumber;

    @Value("${aaa}")
    private String aaa;

    @GetMapping(value = "/getAaa")
    public String getAaa(){
        return aaa;
    }

    @GetMapping("/getOrder")
    public String getOrder(){
        return orderProperties.toString();
    }

    @GetMapping("/getOrderNumber")
    public String getOrderNumber(){
        return orderNumber;
    }

    @GetMapping("/getOrderConfig")
    public String getOrderConfig() throws NacosException {
        ConfigService configService = nacosConfigManager.getConfigService();
        log.info("Nacos配置服务器地址: {}", configService.getServerStatus());
        String config = configService.getConfig("jwp-msc", "DEFAULT_GROUP", 10000L);
        return "调试信息已输出到日志 : " + config;
    }
}
