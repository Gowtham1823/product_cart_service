package org.projects.product_cart_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients (basePackages = "org.projects.product_cart_service.Clients")
public class ProductCartServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductCartServiceApplication.class, args);
    }

}
