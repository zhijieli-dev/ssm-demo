package com.example.dto.response;

import com.example.bean.User;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class OrderResponseDTO implements Serializable {

    @Schema(name = "Order Id")
    private Long orderId;

    @Schema(name = "Order Number")
    private String orderNumber;

    @Schema(name = "Order Price")
    private BigDecimal orderPrice;

    @Schema(name = "User Id")
    private Long orderUserId;

    private User user;

}
