package com.stschool.ecommerce.productservice.dto.request;

import com.stschool.ecommerce.productservice.enums.Category;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ProductRequestDto {
    private String name;
    private double maxRetailPrice;
    private float discountPercentage;
    private Category category;
    private String company;
}
