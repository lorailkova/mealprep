package com.example.mealprep.controller;

import com.example.mealprep.dto.DTOMapper;
import com.example.mealprep.dto.UserDTO;
import com.example.mealprep.model.User;
import com.example.mealprep.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserDTO> createUser(@RequestBody UserDTO userDTO) {
        User user = DTOMapper.toUser(userDTO);
        User created = userService.createUser(user);
        return ResponseEntity.ok(DTOMapper.toUserDTO(created));
    }

    @GetMapping("/{id}/")
    public ResponseEntity<UserDTO> getUser(@PathVariable Long id) {
        User user = userService.getUserById(id);
        return ResponseEntity.ok(DTOMapper.toUserDTO(user));
    }
}
