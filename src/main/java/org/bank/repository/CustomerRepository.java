package org.bank.repository;

import org.bank.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    // JpaRepository sayəsində save(), findAll(), findById() kimi metodlar hazır gəlir.
}