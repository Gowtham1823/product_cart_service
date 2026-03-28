package org.projects.product_cart_service.Clients;

import org.projects.product_cart_service.DTOs.AddressDTO;
import org.projects.product_cart_service.DTOs.CheckoutRequestDTO;
import org.projects.product_cart_service.DTOs.CreateOrderRequest;
import org.springframework.cloud.openfeign.FeignAutoConfiguration;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(
    name = "order-payment-service")
public interface OrderServiceClient {

    @PostMapping("/orders/checkout")
    //Above mapping should be created in OrderServiceController to ensure it receives the request from FeignClient
    void createOrder(@RequestBody CreateOrderRequest createOrderRequest, @RequestHeader("Authorization") String token);
}
