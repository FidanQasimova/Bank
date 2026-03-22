package org.bank.service;

import lombok.RequiredArgsConstructor;
import org.bank.dto.CustomerResponse;
import org.bank.entity.Customer;
import org.bank.entity.CustomerStatus;
import org.bank.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository repository;

    public List<CustomerResponse> getAllCustomers() {
        return repository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public CustomerResponse getCustomerById(Long id) {
        Customer customer = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Müştəri tapılmadı: " + id));
        return mapToResponse(customer);
    }

    private CustomerResponse mapToResponse(Customer customer) {
        return CustomerResponse.builder()
                .id(customer.getId())
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .email(customer.getEmail())
                .status(String.valueOf(customer.getStatus()))
                .build();
    }
    public void updateCustomer(Long id, CustomerResponse request) {
        Customer customer = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Müştəri tapılmadı"));
        customer.setFirstName(request.getFirstName());
        customer.setLastName(request.getLastName());
        repository.save(customer);
    }

    public void deleteCustomer(Long id) {
        Customer customer = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Müştəri tapılmadı"));
        customer.setStatus(CustomerStatus.valueOf("INACTIVE")); // Bazadan silmirik, statusu dəyişirik [cite: 346, 353]
        repository.save(customer);
    }
}