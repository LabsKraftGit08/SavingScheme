
package com.example.SavingScheme.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SavingScheme.Model.Customer;
import java.util.Optional;
@Repository

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByEmailAndPhone(String email, String phone);
}   