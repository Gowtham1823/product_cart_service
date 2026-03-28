package org.projects.product_cart_service.Repositories;

import org.projects.product_cart_service.Models.Category;
import org.projects.product_cart_service.Models.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Products, Integer> {

    List<Products> findByCategory(Category category);

    Products findByName(String productName);
}
