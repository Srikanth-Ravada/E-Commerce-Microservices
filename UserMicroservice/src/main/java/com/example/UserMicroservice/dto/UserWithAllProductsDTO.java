package com.example.UserMicroservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserWithAllProductsDTO {
    private UserDTO user;
    private List<ProductDTO> product;
}
