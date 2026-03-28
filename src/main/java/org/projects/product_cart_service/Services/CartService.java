package org.projects.product_cart_service.Services;

import jakarta.transaction.Transactional;
import org.projects.product_cart_service.Models.Cart;
import org.projects.product_cart_service.Models.CartItems;
import org.projects.product_cart_service.Models.Products;
import org.projects.product_cart_service.Repositories.CartItemsRepo;
import org.projects.product_cart_service.Repositories.CartRepo;
import org.projects.product_cart_service.Repositories.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static org.hibernate.internal.util.collections.ArrayHelper.forEach;

@Service
public class CartService {

    @Autowired
    private CartRepo cartRepo;

    @Autowired
    private CartItemsRepo cartItemsRepo;

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private CartItemsService cartItemsService;

    public Cart getAllCartsForUser(String userId) {
        return cartRepo.findByUserId(userId);
    }
    @Transactional
    public void deleteCart(List<CartItems> cartItemsToBeDeleted,String userId) {

        Cart cart = cartRepo.findByUserId(userId);
        double totalPriceAfterDelete = 0.0;
        List<CartItems> existingCartItems = cartItemsRepo.findAllByCart_Id(cart.getId());
        for(CartItems delItem : cartItemsToBeDeleted)
        {
            for(CartItems itemInCart : existingCartItems)
            {
                if(delItem.getProduct().getProductId()==itemInCart.getProduct().getProductId() && (delItem.getReq_qty()==itemInCart.getReq_qty()))
                {
                    cart.getCartItems().remove(itemInCart); //remove the item from the cart first so that deleting item will disassociate the item from cart table.
                    cartItemsRepo.deleteByProduct_ProductId(delItem.getProduct().getProductId());
                } else if (delItem.getProduct().getProductId()==itemInCart.getProduct().getProductId() && (delItem.getReq_qty()<itemInCart.getReq_qty())) {
                    itemInCart.setReq_qty(itemInCart.getReq_qty()-delItem.getReq_qty());
                }
            }
        }
        for(CartItems allCartItemsForUser: cart.getCartItems())
        {
            totalPriceAfterDelete += allCartItemsForUser.getReq_qty()*allCartItemsForUser.getProduct().getPrice();
        }
        cart.setTotalCartPrice(totalPriceAfterDelete);
        cartRepo.save(cart);

    }

    @Transactional
    public Cart addOrUpdateCart(List<CartItems> incomingCartItems, String userId) {
        //find if the user has a cart already
        Cart cart = cartRepo.findByUserId(userId);
        double totalPrice = 0.0;
        if (cart == null) {
            cart = new Cart();
            cart.setUserId(userId);
            cart.setCartItems(new ArrayList<>()); // initialize empty list
        }
        List<CartItems> existingCartItems = cartItemsRepo.findAllByCart_Id(cart.getId());
            for(CartItems item : incomingCartItems){
                //check if the newCartItems are in the DB
                Products incomingProduct = productRepo.findById(item.getProduct().getProductId()).orElse(null);

                if (!incomingProduct.isAvailable() || incomingProduct.getQuantity() < item.getReq_qty()) {
                    throw new RuntimeException("Product " + incomingProduct.getName() + " is not available in requested quantity.");
                }


                // check if product already exists in the user's cart
                CartItems existingItem = null;
                for (CartItems dbCart : existingCartItems) {
                    if (dbCart.getProduct().getProductId()==(incomingProduct.getProductId())) {
                        existingItem = dbCart;
                        break;
                    }
                }

                if (existingItem != null) {
                    // update quantity if already in cart
                    existingItem.setReq_qty(existingItem.getReq_qty() + item.getReq_qty());
                } else {
                    // add new product to cart
                    item.setCart(cart);
                    item.setProduct(incomingProduct);
                    cart.getCartItems().add(item);
                }
            }

            //calculating the Cart Total Price:
            for(CartItems allCartItemsForUser: cart.getCartItems())
            {
                totalPrice += allCartItemsForUser.getReq_qty() * allCartItemsForUser.getProduct().getPrice();
            }

            cart.setTotalCartPrice(totalPrice);
            return cartRepo.save(cart);
    }

    @Transactional
    public void deleteCartById(int id) {
        cartRepo.deleteById(id);
    }
}
