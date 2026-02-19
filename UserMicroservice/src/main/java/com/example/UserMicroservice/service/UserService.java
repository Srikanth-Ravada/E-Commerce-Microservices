package com.example.UserMicroservice.service;

import com.example.UserMicroservice.dto.UserDTO;
import com.example.UserMicroservice.entity.User;
import com.example.UserMicroservice.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private UserRepo userRepo;

    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    private UserDTO toDTO(User user){
        return new UserDTO(user.getId(),user.getName(),user.getEmail());
    }

    private User toEntity(UserDTO userDTO){
        return User.builder()
                .name(userDTO.getName())
                .email(userDTO.getEmail())
                .build();
    }

    public UserDTO create(UserDTO userDTO) {
        return toDTO(userRepo.save(toEntity(userDTO)));
    }

    public List<UserDTO> findAll() {
        return userRepo.findAll().stream().map(this::toDTO).toList();
    }

    public UserDTO findById(Long id) {
        return toDTO(userRepo.findById(id).orElse(null));
    }

    public  UserDTO update(Long id, UserDTO userDTO) {
        return userRepo.findById(id).map(u->{
            u.setName(userDTO.getName());
            u.setEmail(userDTO.getEmail());
            return toDTO(userRepo.save(u));
        }).orElse(null);
    }

    public void deleteById(Long id) {
        userRepo.deleteById(id);
    }
}
