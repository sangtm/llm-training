package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.InventoryTransaction;
import io.bootify.llm_tranining.domain.ProductLot;
import io.bootify.llm_tranining.domain.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;


public interface InventoryTransactionRepository extends JpaRepository<InventoryTransaction, Integer> {

    InventoryTransaction findFirstByProductLot(ProductLot productLot);

    InventoryTransaction findFirstByWarehouse(Warehouse warehouse);

}
