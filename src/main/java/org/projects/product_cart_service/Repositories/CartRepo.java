package org.projects.product_cart_service.Repositories;

import org.projects.product_cart_service.Models.Cart;
import org.projects.product_cart_service.Models.CartItems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartRepo extends JpaRepository<Cart, Integer> {

    Cart findByUserId(String userId);

    void deleteByUserId(String userId);



}
