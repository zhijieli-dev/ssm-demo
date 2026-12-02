package com.example.controller;

import com.example.dto.request.UserRequestDTO;
import com.example.dto.response.UserResponseDTO;
import com.example.exception.UserBusinessException;
import com.example.service.UserService;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("user")
@Tag(name = "User")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("{userId}")
    @ApiResponse(description = "Get user with their orders")
    @Parameter(name = "userId", description = "Id")
    public ResponseEntity<UserResponseDTO> getUserWithOrdersById(@PathVariable("userId") Long id) throws Exception {
        UserResponseDTO user = userService.getUserWithOrdersById(id);
        return ResponseEntity.ok(user);
    }

    @GetMapping
    @ApiResponse(description = "Get all users with their orders")
    public ResponseEntity<List<UserResponseDTO>> getUsersWithOrders() {
        List<UserResponseDTO> users = userService.getUsersWithOrders();
        return ResponseEntity.ok(users);
    }

    @PostMapping
    @Transactional(rollbackFor = UserBusinessException.class)
    public ResponseEntity<UserResponseDTO> addUser(@RequestBody @Valid UserRequestDTO userRequestDTO) throws Exception {
        UserResponseDTO userResponseDTO = userService.addUser(userRequestDTO);
        return ResponseEntity.ok(userResponseDTO);
    }

    @PutMapping("{userId}")
    @Transactional(rollbackFor = UserBusinessException.class)
    public ResponseEntity<UserResponseDTO> updateUserById(@RequestBody @Valid UserRequestDTO userRequestDTO, @PathVariable("userId") Long id) throws Exception {
        UserResponseDTO userResponseDTO = userService.updateUserById(userRequestDTO, id);
        return ResponseEntity.ok(userResponseDTO);
    }

    @DeleteMapping("{userId}")
    @Transactional(rollbackFor = UserBusinessException.class)
    public ResponseEntity<Object> deleteUserById(@PathVariable("userId") Long id) throws Exception {
        userService.deleteUserById(id);
        return ResponseEntity.ok(null);
    }

    @PostConstruct()
    public void methodCreated() {
        System.out.println("User Controller Method Created");
    }

    @PreDestroy()
    public void methodDestroy() {
        System.out.println("User Controller Method Destroy");
    }

}
