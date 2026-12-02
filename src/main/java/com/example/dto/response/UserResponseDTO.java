package com.example.dto.response;

import com.example.bean.Order;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class UserResponseDTO implements Serializable {

    private Long userId;
    private String userName;
    private Integer userAge;
    private List<Order> userOrders;

    public UserResponseDTO(){}
    public UserResponseDTO(Long id, String username, Integer age, List<Order> orders) {
        this.userId = id;
        this.userName = username;
        this.userAge = age;
        this.userOrders = orders;
    }

}
