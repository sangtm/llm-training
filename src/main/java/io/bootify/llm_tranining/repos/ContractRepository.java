package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.Contract;
import io.bootify.llm_tranining.domain.Partner;
import io.bootify.llm_tranining.domain.PurchaseRequest;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ContractRepository extends JpaRepository<Contract, Integer> {

    Contract findFirstByPartner(Partner partner);

    Contract findFirstByPurchaseRequest(PurchaseRequest purchaseRequest);

}
