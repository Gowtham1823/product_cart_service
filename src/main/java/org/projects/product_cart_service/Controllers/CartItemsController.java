package org.projects.product_cart_service.Controllers;

import org.projects.product_cart_service.Models.Cart;
import org.projects.product_cart_service.Services.CartItemsService;
import org.projects.product_cart_service.Services.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cartitems")
public class CartItemsController {

    @Autowired
    private CartItemsService cartItemsService;
    @Autowired
    private CartService cartService;

    @DeleteMapping("/delete")
    public void deleteCartItemsByUser(String userID)
    {
        Cart cart = cartService.getAllCartsForUser(userID);
        System.out.println("Cart Id for the User: "+userID+" is: "+cart.getId());
        cartItemsService.deleteCartItemsByCartId(cart.getId());
        cartService.deleteCartById(cart.getId());
    }
}
