package org.bank.controller;

import lombok.RequiredArgsConstructor;
import org.bank.dto.CustomerResponse;
import org.bank.service.CustomerService;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
@Tag(name = "Customer API", description = "Müştəri idarəetmə sistemi")
public class CustomerController {
    private final CustomerService service;

    @Operation(summary = "Bütün müştəriləri gətir")
    @GetMapping
    public List<CustomerResponse> getAll() {
        return service.getAllCustomers();
    }

    @Operation(summary = "ID-yə görə müştəri tap")
    @GetMapping("/{id}")
    public CustomerResponse getById(@PathVariable Long id) {
        return service.getCustomerById(id);
    }

    @Operation(summary = "Müştəri məlumatlarını yenilə")
    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @RequestBody CustomerResponse request) {
        service.updateCustomer(id, request);
    }

    @Operation(summary = "Müştərini deaktiv et (Soft Delete)")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteCustomer(id);
    }

}