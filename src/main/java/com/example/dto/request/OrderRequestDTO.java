package com.example.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderRequestDTO {

    @Schema(name = "Order Number")
    @NotBlank
    private String orderNumber;

    @Schema(name = "Order Price")
    @NotNull
    private BigDecimal orderPrice;

    @Schema(name = "User Id")
    @NotNull
    private Long orderUserId;

}
