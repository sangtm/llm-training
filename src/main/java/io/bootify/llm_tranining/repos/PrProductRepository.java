package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.Partner;
import io.bootify.llm_tranining.domain.PrProduct;
import io.bootify.llm_tranining.domain.Product;
import io.bootify.llm_tranining.domain.PurchaseRequest;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PrProductRepository extends JpaRepository<PrProduct, Integer> {

    PrProduct findFirstByProduct(Product product);

    PrProduct findFirstByPurchaseRequest(PurchaseRequest purchaseRequest);

    PrProduct findFirstByPartner(Partner partner);

}
