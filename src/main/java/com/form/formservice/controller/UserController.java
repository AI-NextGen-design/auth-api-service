package com.form.formservice.controller;

import com.form.formservice.dto.CreateUserDTO;
import com.form.formservice.dto.LoginRequestDTO;
import com.form.formservice.dto.LoginResponseDTO;
import com.form.formservice.dto.UserResponseDTO;
import com.form.formservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService userService;

    // CREATE
    @PostMapping
    public UserResponseDTO createUser(@RequestBody CreateUserDTO dto){
        return userService.createUser(dto);
    }

    // GET ALL
    @GetMapping
    public List<UserResponseDTO> getAllUsers(){
        return userService.getAllUsers();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public UserResponseDTO getUserById(@PathVariable Long id){
        return userService.getUserById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public UserResponseDTO updateUser(@PathVariable Long id, @RequestBody CreateUserDTO dto){
        return userService.updateUser(id, dto);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginRequestDTO dto){
        return userService.login(dto);
    }
}