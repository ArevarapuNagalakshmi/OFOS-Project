package com.Payments.Payment.Repositiry;

import com.Payments.Payment.Entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepo extends JpaRepository<PaymentEntity,Long> {
    PaymentEntity findByid(Long id);
}
