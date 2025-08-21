package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.Inventory;
import io.bootify.llm_tranining.domain.ProductLot;
import io.bootify.llm_tranining.domain.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;


public interface InventoryRepository extends JpaRepository<Inventory, Integer> {

    Inventory findFirstByWarehouse(Warehouse warehouse);

    Inventory findFirstByProductLot(ProductLot productLot);

}
