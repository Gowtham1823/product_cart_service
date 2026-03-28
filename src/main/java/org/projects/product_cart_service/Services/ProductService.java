package org.projects.product_cart_service.Services;

import jakarta.transaction.Transactional;
import org.projects.product_cart_service.DTOs.CheckoutProductDTO;
import org.projects.product_cart_service.Models.Category;
import org.projects.product_cart_service.Models.Products;
import org.projects.product_cart_service.Repositories.CategoryRepo;
import org.projects.product_cart_service.Repositories.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductService {


    @Autowired
    private ProductRepo productRepo;
    @Autowired
    private CategoryRepo categoryRepo;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;


    public List<Products> getAllProducts() {
        List<Products> allProducts = productRepo.findAll();
        Map<String, Object> productMap = new HashMap<>();
        for(Products oneProduct: allProducts){
            productMap.put("PRODUCT_"+oneProduct.getProductId(),oneProduct);
        }

        redisTemplate.opsForHash().putAll("PRODUCTS",productMap);
        redisTemplate.expire("PRODUCTS", Duration.ofMinutes(10));
        return allProducts;
    }


    public Products getProductById(int id) {

        Products product = (Products) redisTemplate.opsForHash().get("PRODUCTS","PRODUCT_"+id);
        /*  KeySerializer converts "PRODUCTS" → byte[] to locate the hash
            HashKeySerializer converts "PRODUCT_10" → byte[] to locate the field inside the hash
            HashValueSerializer converts the stored byte[] back → Products Java object
        */

        if(product!=null){
            return product;
        }

        product = productRepo.findById(id).orElse(null);
        if (product != null) {
            redisTemplate.opsForHash().put("PRODUCTS", "PRODUCT_" + id, product);
            /*"PRODUCTS" → Top-level Redis hash key → converted to byte[] using KeySerializer
              "PRODUCT_10" → Field inside the hash → converted to byte[] using HashKeySerializer
               product (Java object) → converted to byte[] using HashValueSerializer
             */
            redisTemplate.expire("PRODUCTS", Duration.ofMinutes(10));
        }



        return product;
    }


    public List<Products> getProductsByCategory(String category) {

        Category cat = categoryRepo.findByName(category);
        return productRepo.findByCategory(cat);
    }

    public Products addProduct(Products product) {
        return productRepo.save(product);
    }

    public Products updateProduct(int id, Products product) {
        Products existingProduct = productRepo.findById(id).orElse(null);
        if (existingProduct != null) {
            existingProduct.setName(product.getName());
            existingProduct.setPrice(product.getPrice());
            existingProduct.setCategory(product.getCategory());
            return productRepo.save(existingProduct);
        }
        return null;
    }

    @Transactional
    public void deleteProduct(int id) {
        productRepo.deleteById(id);
    }

    @Transactional
    public void updateStock(List<CheckoutProductDTO> orderedItems) {
        for(CheckoutProductDTO item: orderedItems){
            Products product = productRepo.findByName(item.getProductName());
            product.setQuantity(product.getQuantity()- item.getReq_Qty());
            productRepo.save(product);
        }
    }
}
