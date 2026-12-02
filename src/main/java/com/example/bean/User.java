package com.example.bean;

import lombok.Data;

import java.io.Serializable;

@Data
public class User implements Serializable {

    private Long userId;
    private String userName;
    private Integer userAge;

    public User() {}
    public User(String userName, Integer userAge) {
        this.userName = userName;
        this.userAge = userAge;
    }
    public User(Long id, String userName, Integer userAge) {
        this.userId = id;
        this.userName = userName;
        this.userAge = userAge;
    }

}