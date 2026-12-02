package com.example.service.impl;

import com.example.bean.User;
import com.example.dto.request.UserRequestDTO;
import com.example.dto.response.UserResponseDTO;
import com.example.exception.UserBusinessException;
import com.example.exception.UserTypeExceptionEnum;
import com.example.mapper.UserMapper;
import com.example.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public UserResponseDTO getUserWithOrdersById(Long id) throws UserBusinessException {
        UserResponseDTO userWithOrdersById = userMapper.getUserWithOrdersById(id);
        if(userWithOrdersById == null) {
            throw new UserBusinessException(UserTypeExceptionEnum.USER_SEARCH_ERROR);
        }
        return userWithOrdersById;
    }

    @Override
    public List<UserResponseDTO> getUsersWithOrders() {
        return userMapper.getUsersWithOrders();
    }

    @Override
    public UserResponseDTO addUser(UserRequestDTO userRequestDTO) throws UserBusinessException {
        User user = new User(userRequestDTO.getUserName(), userRequestDTO.getUserAge());
        int row = userMapper.addUser(user);
        if(row != 1) {
            throw new UserBusinessException(UserTypeExceptionEnum.USER_ADD_ERROR);
        }
        return new UserResponseDTO(user.getUserId(), user.getUserName(), user.getUserAge(), null);
    }


    @Override
    public UserResponseDTO updateUserById(UserRequestDTO userRequestDTO, Long id) throws UserBusinessException {
        User user = new User(id, userRequestDTO.getUserName(), userRequestDTO.getUserAge());
        int row = userMapper.updateUserById(user);
        if(row != 1) {
            throw new UserBusinessException(UserTypeExceptionEnum.USER_UPDATE_ERROR);
        }
        return getUserWithOrdersById(user.getUserId());
    }

    @Override
    public void deleteUserById(Long id) throws UserBusinessException {
        int row = userMapper.deleteUserById(id);
        if(row != 1) {
            throw new UserBusinessException(UserTypeExceptionEnum.USER_DELETE_ERROR);
        }
    }


}
