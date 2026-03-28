package org.projects.product_cart_service.DTOs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CheckoutProductDTO {

    private String productName;
    private double price;
    private int req_Qty;

}
