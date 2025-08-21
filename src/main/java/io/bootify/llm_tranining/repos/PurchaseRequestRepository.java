package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.PurchaseRequest;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PurchaseRequestRepository extends JpaRepository<PurchaseRequest, Integer> {
}
