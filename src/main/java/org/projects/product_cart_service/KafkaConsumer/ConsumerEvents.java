package org.projects.product_cart_service.KafkaConsumer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.projects.product_cart_service.DTOs.CheckoutProductDTO;
import org.projects.product_cart_service.Models.Cart;
import org.projects.product_cart_service.Services.CartItemsService;
import org.projects.product_cart_service.Services.CartService;
import org.projects.product_cart_service.Services.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Component
public class ConsumerEvents {

    @Autowired
    private CartService cartService;
    @Autowired
    private CartItemsService cartItemsService;
    @Autowired
    private ProductService productService;

    private static final Logger log = LoggerFactory.getLogger(ConsumerEvents.class);

    @KafkaListener(topics = "NewOrderEvent",groupId = "ClearCart")
    public void deleteCartItemsByUser(String userID)
    {
        Cart cart = cartService.getAllCartsForUser(userID);
        System.out.println("Cart Id for the User: "+userID+" is: "+cart.getId());
        cartItemsService.deleteCartItemsByCartId(cart.getId());
        cartService.deleteCartById(cart.getId());
        log.info("Cart Items has been removed for the User: "+userID);
    }

    @KafkaListener(topics = "OrderPaidEvent",groupId = "StockUpdate")
    public void updateProductStock(String message) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        List<CheckoutProductDTO> orderedItems = objectMapper.readValue(
                message, new TypeReference<List<CheckoutProductDTO>>() {
                }
        );

        productService.updateStock(orderedItems);
        log.info("Available Quantities of the Ordered Products have been updated");
    }
}
