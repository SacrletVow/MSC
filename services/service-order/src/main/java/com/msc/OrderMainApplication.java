package com.msc;

import com.alibaba.nacos.api.annotation.NacosProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class OrderMainApplication {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(OrderMainApplication.class, args);
        System.out.println("Nacos配置: " +
                context.getEnvironment().getProperty("spring.cloud.nacos.config.server-addr"));
    }
}
