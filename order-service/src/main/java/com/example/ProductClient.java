package com.example;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
@FeignClient(
        name = "product-service",
        url = "https://fakestoreapi.com/products"
)
public interface ProductClient {
    @GetMapping
    List<Product> getAllProducts();
}
