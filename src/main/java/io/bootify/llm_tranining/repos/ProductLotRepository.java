package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.Product;
import io.bootify.llm_tranining.domain.ProductLot;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductLotRepository extends JpaRepository<ProductLot, Integer> {

    ProductLot findFirstByProduct(Product product);

}
