package com.example.UserMicroservice.feignClient;

import com.example.UserMicroservice.dto.OrderDTO;
import com.example.UserMicroservice.dto.ProductDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "ProductMicroservice")
public interface ProductClient {


//products

    @GetMapping("/products")
    public List<ProductDTO> getProducts();

    @GetMapping("/products/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Long id);

}
