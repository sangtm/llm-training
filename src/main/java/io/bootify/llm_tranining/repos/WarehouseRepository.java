package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;


public interface WarehouseRepository extends JpaRepository<Warehouse, Integer> {
}
