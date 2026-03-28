package org.projects.product_cart_service.Controllers;

import lombok.RequiredArgsConstructor;
import org.hibernate.query.Order;
import org.projects.product_cart_service.Clients.OrderServiceClient;
import org.projects.product_cart_service.Clients.UserServiceClient;
import org.projects.product_cart_service.DTOs.AddressDTO;
import org.projects.product_cart_service.DTOs.CheckoutProductDTO;
import org.projects.product_cart_service.DTOs.CheckoutRequestDTO;
import org.projects.product_cart_service.DTOs.CreateOrderRequest;
import org.projects.product_cart_service.Models.Cart;
import org.projects.product_cart_service.Models.CartItems;
import org.projects.product_cart_service.Models.Products;
import org.projects.product_cart_service.Services.CartItemsService;
import org.projects.product_cart_service.Services.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
// @RequiredArgsConstructor is needed here because your Feign client field is final.
// Without a constructor, Spring cannot inject the Feign bean, and compilation or runtime errors occur.
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;
    @Autowired
    private CartItemsService cartItemsService;

    private final OrderServiceClient orderServiceClient;
    private final UserServiceClient userServiceClient;

    @GetMapping("/mycart")
    public Cart getCart(Authentication authentication) {
        String userId = authentication.getName();
        return cartService.getAllCartsForUser(userId);
    }

    @DeleteMapping("/delete")
    public void deleteCart(@RequestBody List<CartItems> cartItems,Authentication authentication) {
        String userId = authentication.getName();
        cartService.deleteCart(cartItems,userId);
    }


    @PostMapping("/addorupdate")
    public Cart addorUpdateCart(@RequestBody List<CartItems> cartItems, Authentication authentication) {
        String userId = authentication.getName();
        return cartService.addOrUpdateCart(cartItems,userId);
    }

    @PostMapping("/checkout")
    public ResponseEntity<String> Checkout(@AuthenticationPrincipal Jwt jwt){
        String userId = jwt.getSubject();
        Cart myCart = cartService.getAllCartsForUser(userId);
        CheckoutRequestDTO requestDTO = new CheckoutRequestDTO();
        List<CheckoutProductDTO> checkout = new ArrayList<>();
        List<CartItems> cartItems = myCart.getCartItems();
        double total_price = myCart.getTotalCartPrice();
        for(CartItems item: cartItems)
        {
            CheckoutProductDTO dto = new CheckoutProductDTO();
            dto.setProductName(item.getProduct().getName());
            dto.setReq_Qty(item.getReq_qty());
            dto.setPrice(item.getProduct().getPrice());
            checkout.add(dto);
        }
        //requestDTO.setUserID(userId);
        requestDTO.setProducts(checkout);
        requestDTO.setTotal_price(total_price);
        String authHeader = "Bearer "+jwt.getTokenValue();
        AddressDTO addressDTO = userServiceClient.getDefaultAddress(userId);
        CreateOrderRequest createOrderRequest = new CreateOrderRequest();

        createOrderRequest.setAddressDTO(addressDTO);
        createOrderRequest.setCheckoutRequestDTO(requestDTO);

        orderServiceClient.createOrder(createOrderRequest, authHeader);
        return ResponseEntity.ok("Checkout data sent to OrderService successfully.");
    }
}
