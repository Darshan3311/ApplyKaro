package com.applykaro.zidio_internship.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.applykaro.zidio_internship.entities.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

}
