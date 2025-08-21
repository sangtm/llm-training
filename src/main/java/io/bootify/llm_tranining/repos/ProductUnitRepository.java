package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.ProductUnit;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductUnitRepository extends JpaRepository<ProductUnit, Integer> {
}
