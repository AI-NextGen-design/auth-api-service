package com.form.formservice.service;

import com.form.formservice.config.JwtUtils;
import com.form.formservice.dto.CreateUserDTO;
import com.form.formservice.dto.LoginRequestDTO;
import com.form.formservice.dto.LoginResponseDTO;
import com.form.formservice.dto.UserResponseDTO;
import com.form.formservice.entity.User;
import com.form.formservice.exceptions.UserNotFoundException;
import com.form.formservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtils jwtUtils;

    // CREATE
    public UserResponseDTO createUser(CreateUserDTO dto){
        User user = mapToEntity(dto);
        User savedUser = userRepository.save(user);

        return mapToDTO(savedUser);
    }

    // GET ALL
    public List<UserResponseDTO> getAllUsers(){
        return userRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    // GET BY ID
    public UserResponseDTO getUserById(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User Not Found with id " + id));
        return mapToDTO(user);
    }

    // UPDATE
    public UserResponseDTO updateUser(Long id, CreateUserDTO dto){

        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User Not Found"));

        existingUser.setName(dto.getName());
        existingUser.setEmail(dto.getEmail());
        existingUser.setCity(dto.getCity());
        existingUser.setState(dto.getState());

        User updatedUser = userRepository.save(existingUser);
        return mapToDTO(updatedUser);
    }

    // DELETE
    public void deleteUser(Long id){

        if(!userRepository.existsById(id)){
            throw new UserNotFoundException("User Not Found with id " + id);
        }
        userRepository.deleteById(id);
    }

    // 🔄 DTO → Entity
    private User mapToEntity(CreateUserDTO dto){
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setCity(dto.getCity());
        user.setState(dto.getState());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        return user;
    }

    // 🔄 Entity → DTO
    private UserResponseDTO mapToDTO(User user){
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        return dto;
    }

    public LoginResponseDTO login(LoginRequestDTO dto){

        User user = userRepository.findAll()
                .stream()
                .filter(u -> u.getEmail().equals(dto.getEmail()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        if(user.getPassword() == null || !passwordEncoder.matches(dto.getPassword(), user.getPassword())){
            throw new RuntimeException("Invalid password");
        }

        String token = jwtUtils.generateToken(user.getEmail());

        return new LoginResponseDTO("Login successful", token);
    }
}
