package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.ProductLot;
import io.bootify.llm_tranining.domain.TransferOrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TransferOrderDetailRepository extends JpaRepository<TransferOrderDetail, Integer> {

    TransferOrderDetail findFirstByProductLot(ProductLot productLot);

}
