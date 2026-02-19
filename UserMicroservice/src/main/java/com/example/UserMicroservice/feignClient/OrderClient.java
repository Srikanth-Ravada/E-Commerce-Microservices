package com.example.UserMicroservice.feignClient;


import com.example.UserMicroservice.dto.OrderDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "OrderMicroservice")
public interface OrderClient {


//Orders

    @GetMapping("/orders")
    public ResponseEntity<List<OrderDTO>> getAllOrders();

    @GetMapping("/orders/{id}")
    public ResponseEntity<OrderDTO> getOrderById(@PathVariable Long id);

    @PostMapping("/orders")
    public OrderDTO placeOrder(@RequestParam Long productId, @RequestParam Integer quantity);

}
