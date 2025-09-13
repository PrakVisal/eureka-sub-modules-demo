package com.example;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    final private ProductClient productClient;

    public List<Product> getAllProducts() {
        return productClient.getAllProducts();
    }
}
