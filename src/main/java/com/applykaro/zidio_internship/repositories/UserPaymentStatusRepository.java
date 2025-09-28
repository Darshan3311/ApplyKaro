package com.applykaro.zidio_internship.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.applykaro.zidio_internship.entities.UserPaymentStatus;

@Repository
public interface UserPaymentStatusRepository extends JpaRepository<UserPaymentStatus, Long> {

    Optional<UserPaymentStatus> findByUserId(Long userId);
}
