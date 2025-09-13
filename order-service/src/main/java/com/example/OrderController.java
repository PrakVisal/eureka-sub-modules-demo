package com.example;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
    @Value("${server.port}")
    private String port;
    private final OrderService orderService;
    @GetMapping("/hello")
    public String hello(){
        System.out.println(port);
        return "Hello From Order Service";
    }

    @GetMapping("/product")
    public List<Product> getAllProducts(){
        return orderService.getAllProducts();
    }
}
