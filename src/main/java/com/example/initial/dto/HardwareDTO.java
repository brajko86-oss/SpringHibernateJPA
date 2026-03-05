package com.example.initial.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class HardwareDTO {
    @NotBlank(message = "hardware name cannot be null")
    private String hardwareName;
    @NotBlank(message = "hardware code cannot be null")
    private String hardwareCode;
    @DecimalMin(value = "0.0", message = "hardware price must be positive")
    private BigDecimal hardwarePrice;
    @NotNull(message = "category name cannot be null")
    private String categoryName;
}
