package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.Product;
import io.bootify.llm_tranining.domain.ProductUnit;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductRepository extends JpaRepository<Product, Integer> {

    Product findFirstByProductUnit(ProductUnit productUnit);

}
