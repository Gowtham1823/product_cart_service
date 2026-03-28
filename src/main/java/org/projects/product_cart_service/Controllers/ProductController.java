package org.projects.product_cart_service.Controllers;

import org.projects.product_cart_service.DTOs.CheckoutProductDTO;
import org.projects.product_cart_service.Models.Products;
import org.projects.product_cart_service.Services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/all")
    public List<Products> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Products getProductById(@PathVariable int id) {
        return productService.getProductById(id);
    }
    @GetMapping("/category/{category}")
    public List<Products> getProductsByCategory(@PathVariable String category) {

        return productService.getProductsByCategory(category);
    }

    @PostMapping("/crud/add")
    public ResponseEntity<Products> addProduct(@RequestBody Products product, Authentication authentication) {
        String username = authentication.getName();
        System.out.println("User " + username + " is adding a new product.");
        productService.addProduct(product);
        return ResponseEntity.ok(product);
    }

    @PutMapping("/crud/update/{id}")
    public ResponseEntity<Products> updateProduct(@PathVariable int id, @RequestBody Products product, Authentication authentication) {
        String username = authentication.getName();
        System.out.println("User " + username + " is updating product with ID: " + id);
        productService.updateProduct(id, product);
        return ResponseEntity.ok(product);
    }

    @PutMapping("/crud/updateqty")
    public ResponseEntity<String> updateProductStock(@RequestBody List<CheckoutProductDTO> orderedItems) {

        productService.updateStock(orderedItems);
        return ResponseEntity.ok("Available Quantities of the Ordered Products have been updated");
    }

    @DeleteMapping("/crud/delete/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id, Authentication authentication) {
        String username = authentication.getName();
        System.out.println("User " + username + " is deleting product with ID: " + id);
        productService.deleteProduct(id);
        return ResponseEntity.ok("Product deleted successfully.");
    }

}
