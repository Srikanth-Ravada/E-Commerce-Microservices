package com.example.UserMicroservice.controller;

import com.example.UserMicroservice.dto.*;
import com.example.UserMicroservice.feignClient.OrderClient;
import com.example.UserMicroservice.feignClient.ProductClient;
import com.example.UserMicroservice.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private UserService userService;
    private ProductClient productClient;
    private OrderClient orderClient;

    public UserController(UserService userService, ProductClient productClient, OrderClient orderClient) {
        this.userService = userService;
        this.productClient = productClient;
        this.orderClient = orderClient;
    }

    @PostMapping
    public ResponseEntity<UserDTO> createUser(@RequestBody UserDTO userDTO){
        return ResponseEntity.ok(userService.create(userDTO));
    }

    @GetMapping
    public ResponseEntity<List<UserDTO>> findAll(){
        return ResponseEntity.ok(userService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUser(@PathVariable Long id){
        return ResponseEntity.ok(userService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable Long id,@RequestBody UserDTO userDTO){
        UserDTO updated= userService.update(id,userDTO);
        return updated==null?ResponseEntity.notFound().build():ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<UserDTO> deleteUser(@PathVariable Long id){
        userService.deleteById(id);
        return ResponseEntity.ok().build();
    }

//    Mapping for products

    @GetMapping("/{userId}/products")
    public ResponseEntity<UserWithAllProductsDTO> getUserProducts(@PathVariable Long userId){
        UserDTO user=userService.findById(userId);
        if(user==null){
            return ResponseEntity.notFound().build();
        }
        List<ProductDTO> product=productClient.getProducts();
        UserWithAllProductsDTO response = new UserWithAllProductsDTO(user, product);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{userId}/products/{productId}")
    public ResponseEntity<UserProductDTO> getUserProduct(@PathVariable Long userId, @PathVariable Long productId){
        UserDTO user=userService.findById(userId);
        if(user==null){
            return ResponseEntity.notFound().build();
        }
        ProductDTO product =productClient.getProductById(productId).getBody();
        UserProductDTO response = new UserProductDTO(user, product);
        return ResponseEntity.ok(response);
    }


//Mapping for orders

    @GetMapping("/{userId}/orders")
    public ResponseEntity<UserWithAllOrdersDTO> getUserOrders(@PathVariable Long userId){
        UserDTO user=userService.findById(userId);
        if(user==null){
            return ResponseEntity.notFound().build();
        }
        List<OrderDTO> orders=orderClient.getAllOrders().getBody();
        UserWithAllOrdersDTO response = new UserWithAllOrdersDTO(user, orders);
        return ResponseEntity.ok(response);
    }


    @GetMapping("/{userId}/orders/{orderId}")
    public ResponseEntity<UserOrderDTO> getUserOrder(@PathVariable Long userId, @PathVariable Long orderId){
        UserDTO user=userService.findById(userId);
        if(user==null){
            return ResponseEntity.notFound().build();
        }
        OrderDTO order=orderClient.getOrderById(orderId).getBody();
        UserOrderDTO response = new UserOrderDTO(user, order);
        return ResponseEntity.ok(response);
    }


    @PostMapping("/{userId}/orders")
    public ResponseEntity<OrderDTO> createOrder(@PathVariable Long userId, @RequestParam Long productId, @RequestParam Integer quantity){
        UserDTO user=userService.findById(userId);
        if(user==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(orderClient.placeOrder(productId,quantity));
    }

}
