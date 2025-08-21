package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.PurchaseRequest;
import io.bootify.llm_tranining.domain.PurchaseRequestHistory;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PurchaseRequestHistoryRepository extends JpaRepository<PurchaseRequestHistory, Integer> {

    PurchaseRequestHistory findFirstByPurchaseRequest(PurchaseRequest purchaseRequest);

}
