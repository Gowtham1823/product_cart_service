package org.projects.product_cart_service.DTOs;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class CreateOrderRequest {
    private AddressDTO addressDTO;
    private CheckoutRequestDTO checkoutRequestDTO;

    public AddressDTO getAddressDTO() {
        return addressDTO;
    }

    public void setAddressDTO(AddressDTO addressDTO) {
        this.addressDTO = addressDTO;
    }

    public CheckoutRequestDTO getCheckoutRequestDTO() {
        return checkoutRequestDTO;
    }

    public void setCheckoutRequestDTO(CheckoutRequestDTO checkoutRequestDTO) {
        this.checkoutRequestDTO = checkoutRequestDTO;
    }
}
