package org.projects.product_cart_service.DTOs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CheckoutRequestDTO {

    //private String UserID;
    private List<CheckoutProductDTO> products;
    private double total_price;
}
