package org.projects.product_cart_service.Services;

import jakarta.transaction.Transactional;
import org.projects.product_cart_service.Models.CartItems;
import org.projects.product_cart_service.Repositories.CartItemsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartItemsService {

    @Autowired
    private CartItemsRepo cartItemsRepo;

    public boolean checkProductAvailability(int product_Id) {
        if(cartItemsRepo.existsByProduct_ProductId(product_Id)) {
            return true;
        }
        else {
            return false;
        }

    }

    public List<CartItems> getCartItemsByUserId(int cartId) {
        return cartItemsRepo.findAllByCart_Id(cartId);
    }

    @Transactional
    public void deleteCartItemsByCartId(int cartId) {
        cartItemsRepo.deleteAllByCart_Id(cartId);
    }
}
