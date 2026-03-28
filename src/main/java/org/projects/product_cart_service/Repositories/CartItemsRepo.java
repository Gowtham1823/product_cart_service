package org.projects.product_cart_service.Repositories;

import jakarta.persistence.criteria.CriteriaBuilder;
import org.projects.product_cart_service.Models.CartItems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemsRepo extends JpaRepository<CartItems, Integer> {


    boolean existsByProduct_ProductId(int productId);

    CartItems findByProduct_ProductId(int productId);

    List<CartItems> findAllByCart_Id(int id);

    void deleteByProduct_ProductId(int productId);

    void deleteAllByCart_Id(int cartId);
}
