package com.stschool.ecommerce.productservice.dto.response;


import com.stschool.ecommerce.productservice.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductResponseDto {
    private String id;
    private String name;
    private double maxRetailPrice;
    private Status status;
}
