package org.projects.product_cart_service.Clients;

import org.projects.product_cart_service.DTOs.AddressDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "UserAuthService")
public interface UserServiceClient {

    @GetMapping("/user/address/getdefault")
    public AddressDTO getDefaultAddress(@RequestParam String userID);
}
