package com.rentavehiculos.backend.controller;

import com.rentavehiculos.backend.dto.CustomerRequest;
import com.rentavehiculos.backend.entity.Customer;
import com.rentavehiculos.backend.repository.CustomerRepository;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // Consultar todos los clientes
    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    // Consultar un cliente
    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable Integer id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No se encontró el cliente"));
    }

    // Registrar un cliente
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Customer createCustomer(@RequestBody CustomerRequest request) {
        Customer customer = new Customer();
        updateCustomerData(customer, request);
        return customerRepository.save(customer);
    }

    // Actualizar un cliente
    @PutMapping("/{id}")
    public Customer updateCustomer(
            @PathVariable Integer id,
            @RequestBody CustomerRequest request) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No se encontró el cliente"));

        updateCustomerData(customer, request);
        return customerRepository.save(customer);
    }

    private void updateCustomerData(Customer customer, CustomerRequest request) {
        customer.setFullName(request.getFullName());
        customer.setAddress(request.getAddress());
        customer.setBirthDate(request.getBirthDate());
        customer.setPhone(request.getPhone());
    }
}