package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.TransferOrder;
import io.bootify.llm_tranining.domain.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TransferOrderRepository extends JpaRepository<TransferOrder, Integer> {

    TransferOrder findFirstByFromWarehouse(Warehouse warehouse);

    TransferOrder findFirstByToWarehouse(Warehouse warehouse);

}
