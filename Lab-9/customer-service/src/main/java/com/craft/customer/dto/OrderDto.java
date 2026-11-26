package com.craft.customer.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class OrderDto {

    private Long id;
    private String product;
    private Integer quantity;
    private Double price;
    private String customerId;
}
