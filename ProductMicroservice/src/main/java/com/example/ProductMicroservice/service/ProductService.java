package com.example.ProductMicroservice.service;

import com.example.ProductMicroservice.dto.ProductDTO;
import com.example.ProductMicroservice.entity.Products;
import com.example.ProductMicroservice.repository.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private ProductRepo productRepo;

    private ProductService(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    private ProductDTO toDTO(Products products){
        return new ProductDTO(products.getId(),products.getName(),products.getDescription(),products.getPrice());
    }

    private Products toEntity(ProductDTO productDTO){
        return Products.builder()
                .name(productDTO.getName())
                .description(productDTO.getDescription())
                .price(productDTO.getPrice())
                .build();
    }

    public ProductDTO create(ProductDTO productDTO){
        return toDTO(productRepo.save(toEntity(productDTO)));
    }


    public List<ProductDTO> getAll() {
        return productRepo.findAll().stream().map(this::toDTO).toList();
    }

    public ProductDTO getById(Long id) {
        return toDTO(productRepo.findById(id).orElse(null));
    }

    public ProductDTO update(Long id, ProductDTO dto) {
        return productRepo.findById(id).map(p->{
            p.setName(dto.getName());
            p.setDescription(dto.getDescription());
            p.setPrice(dto.getPrice());
            return toDTO(productRepo.save(p));
        }).orElse(null);
    }

    public void delete(Long id) {
        productRepo.deleteById(id);
    }
}
