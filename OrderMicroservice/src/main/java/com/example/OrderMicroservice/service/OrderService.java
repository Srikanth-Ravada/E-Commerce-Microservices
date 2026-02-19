package com.example.OrderMicroservice.service;

import com.example.OrderMicroservice.dto.OrderDTO;
import com.example.OrderMicroservice.dto.ProductDTO;
import com.example.OrderMicroservice.entity.Order;
import com.example.OrderMicroservice.feignClient.FeignInterface;
import com.example.OrderMicroservice.repository.OrderRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private OrderRepo orderRepo;
    private FeignInterface feignInterface;

    private Order toEntity(OrderDTO orderDTO) {
        return Order.builder()
                .productId(orderDTO.getProductId())
                .productName(orderDTO.getProductName())
                .quantity(orderDTO.getQuantity())
                .totalPrice(orderDTO.getTotalPrice())
                .build();
    }

    private OrderDTO toDTO(Order order) {
        return new  OrderDTO(order.getOrderId(),order.getProductId(),order.getProductName(),order.getQuantity(),order.getTotalPrice());
    }

    public OrderService(OrderRepo orderRepo, FeignInterface feignInterface) {
        this.orderRepo = orderRepo;
        this.feignInterface = feignInterface;
    }

//    public Order placeOrder(Long productId, Integer quantity) {
//        ProductDTO product = feignInterface.getProductById(productId).getBody();
//        double totalPrice = product.getPrice() * quantity;
//        Order order = new Order();
//        order.setProductId(productId);
//        order.setQuantity(quantity);
//        order.setTotalPrice(totalPrice);
//        return orderRepo.save(order);
//    }

    public OrderDTO placeOrder(Long productId, Integer quantity){
        ProductDTO product = feignInterface.getProductById(productId).getBody();
        double totalPrice = product.getPrice() * quantity;
        Order order = new Order();
        order.setProductId(productId);
        order.setProductName(product.getName());
        order.setQuantity(quantity);
        order.setTotalPrice(totalPrice);
        return toDTO(orderRepo.save(order));
    }

//    public List<Order> getOrders() {
//        return orderRepo.findAll();
//    }

    public List<OrderDTO> getOrders() {
        return orderRepo.findAll().stream().map(this::toDTO).toList();
    }

//    public Order getOrderById(Long orderId) {
//        return orderRepo.findById(orderId).get();
//    }

    public OrderDTO getOrderById(Long orderId) {
        return toDTO(orderRepo.findById(orderId).get());
    }
}
