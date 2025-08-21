package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.Payment;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PaymentRepository extends JpaRepository<Payment, Integer> {
}
