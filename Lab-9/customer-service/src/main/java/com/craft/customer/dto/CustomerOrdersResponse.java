package com.craft.customer.dto;

import com.craft.customer.model.Customer;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class CustomerOrdersResponse {

    private Customer customer;
    private List<OrderDto> orders;
}
