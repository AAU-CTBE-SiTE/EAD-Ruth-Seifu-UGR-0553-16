package com.craft.customer.service;

import com.craft.customer.dto.CustomerOrdersResponse;
import com.craft.customer.dto.OrderDto;
import com.craft.customer.model.Customer;
import com.craft.customer.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final RestClient orderServiceRestClient;

    @Autowired
    public CustomerService(CustomerRepository customerRepository, RestClient orderServiceRestClient) {
        this.customerRepository = customerRepository;
        this.orderServiceRestClient = orderServiceRestClient;
    }

    public Customer saveCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer getCustomerById(String id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
    }

    public Customer updateCustomer(String id, Customer customer) {
        Customer existingCustomer = getCustomerById(id);
        existingCustomer.setName(customer.getName());
        existingCustomer.setEmail(customer.getEmail());
        return customerRepository.save(existingCustomer);
    }

    public void deleteCustomer(String id) {
        if (!customerRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found");
        }
        customerRepository.deleteById(id);
    }

    public CustomerOrdersResponse getCustomerWithOrders(String customerId) {
        Customer customer = getCustomerById(customerId);
        return new CustomerOrdersResponse(customer, fetchOrders(customerId));
    }

    public CustomerOrdersResponse getCustomerWithOrdersByName(String name) {
        Customer customer = customerRepository.findFirstByNameIgnoreCase(name)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
        return new CustomerOrdersResponse(customer, fetchOrders(customer.getId()));
    }

    private List<OrderDto> fetchOrders(String customerId) {
        List<OrderDto> orders = orderServiceRestClient.get()
                .uri("/api/orders/customer/{customerId}", customerId)
                .retrieve()
                .body(new ParameterizedTypeReference<List<OrderDto>>() {});

        if (orders == null) {
            return List.of();
        }
        return orders;
    }
}
