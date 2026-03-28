package org.projects.product_cart_service.Models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Products {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int productId;
    private String name;
    private String description;
    private double price;
    private int quantity;
    private boolean isAvailable;
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

}
