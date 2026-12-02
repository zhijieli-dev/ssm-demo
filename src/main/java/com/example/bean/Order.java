package com.example.bean;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class Order implements Serializable {

    private Long orderId;
    private String orderNumber;
    private BigDecimal orderPrice;
    private Long orderUserId;

}