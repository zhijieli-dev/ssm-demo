package com.example.service;

import com.example.dto.request.UserRequestDTO;
import com.example.dto.response.UserResponseDTO;
import com.example.exception.UserBusinessException;
import jakarta.validation.Valid;

import java.util.List;

public interface UserService {

    UserResponseDTO getUserWithOrdersById(Long id) throws UserBusinessException;

    List<UserResponseDTO> getUsersWithOrders();

    UserResponseDTO addUser(UserRequestDTO userRequestDTO) throws UserBusinessException;

    UserResponseDTO updateUserById(UserRequestDTO userRequestDTO, Long id) throws UserBusinessException;

    void deleteUserById(Long id) throws UserBusinessException;
}
