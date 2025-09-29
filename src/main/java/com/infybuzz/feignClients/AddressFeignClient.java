package com.infybuzz.feignClients;

import com.infybuzz.response.AddressResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(value="ADDRESS-SERVICE")
public interface AddressFeignClient {

    @GetMapping("/api/address/getById/{id}")
    AddressResponse getById(@PathVariable int id);
}
