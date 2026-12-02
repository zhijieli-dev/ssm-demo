package com.example.mapper;

import com.example.bean.User;
import com.example.dto.request.UserRequestDTO;
import com.example.dto.response.UserResponseDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper {

    UserResponseDTO getUserWithOrdersById(Long id);

    List<UserResponseDTO> getUsersWithOrders();

    int addUser(User user);

    int updateUserById(User user);

    int deleteUserById(Long id);
}
