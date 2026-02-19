package com.example.UserMicroservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserWithAllOrdersDTO {
    private UserDTO user;
    private List<OrderDTO> order;
}
