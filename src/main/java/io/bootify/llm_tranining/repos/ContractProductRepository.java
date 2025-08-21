package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.ContractProduct;
import io.bootify.llm_tranining.domain.ProductLot;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ContractProductRepository extends JpaRepository<ContractProduct, Integer> {

    ContractProduct findFirstByProductLot(ProductLot productLot);

}
