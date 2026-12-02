package com.example.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserRequestDTO {

    @NotBlank(message = "UserName can't be blank")
    @Schema(name = "username")
    private String userName;

    @Schema(name = "age")
    @NotNull(message = "UserAge can't be null")
    private Integer userAge;

    public UserRequestDTO(){}

    public UserRequestDTO(String username, Integer age) {
        this.userName = username;
        this.userAge = age;
    }

}
