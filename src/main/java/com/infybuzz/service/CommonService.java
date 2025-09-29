package com.infybuzz.service;

import com.infybuzz.feignClients.AddressFeignClient;
import com.infybuzz.response.AddressResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CommonService {
    Logger logger = org.slf4j.LoggerFactory.getLogger(CommonService.class);
    int count =0;

    @Autowired
    AddressFeignClient addressFeignClient;
    @CircuitBreaker(name = "addressService", fallbackMethod = "fallbackGetAddressById")
    public AddressResponse getAddressById1(long addressId) {
        count++;
        logger.info("Inside getAddressById1 {} ", count);
        AddressResponse addressResponse = addressFeignClient.getById((int) addressId);
        return addressResponse;
    }

    private AddressResponse fallbackGetAddressById(long addressId,Throwable th) {
        logger.info("Inside fallbackGetAddressById " ,th);
        return new AddressResponse();
    }


}
