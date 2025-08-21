package io.bootify.llm_tranining.service;

import io.bootify.llm_tranining.domain.Inventory;
import io.bootify.llm_tranining.domain.InventoryTransaction;
import io.bootify.llm_tranining.domain.TransferOrder;
import io.bootify.llm_tranining.domain.Warehouse;
import io.bootify.llm_tranining.model.WarehouseDTO;
import io.bootify.llm_tranining.repos.InventoryRepository;
import io.bootify.llm_tranining.repos.InventoryTransactionRepository;
import io.bootify.llm_tranining.repos.TransferOrderRepository;
import io.bootify.llm_tranining.repos.WarehouseRepository;
import io.bootify.llm_tranining.util.NotFoundException;
import io.bootify.llm_tranining.util.ReferencedWarning;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;
    private final InventoryRepository inventoryRepository;
    private final InventoryTransactionRepository inventoryTransactionRepository;
    private final TransferOrderRepository transferOrderRepository;

    public WarehouseService(final WarehouseRepository warehouseRepository,
            final InventoryRepository inventoryRepository,
            final InventoryTransactionRepository inventoryTransactionRepository,
            final TransferOrderRepository transferOrderRepository) {
        this.warehouseRepository = warehouseRepository;
        this.inventoryRepository = inventoryRepository;
        this.inventoryTransactionRepository = inventoryTransactionRepository;
        this.transferOrderRepository = transferOrderRepository;
    }

    public List<WarehouseDTO> findAll() {
        final List<Warehouse> warehouses = warehouseRepository.findAll(Sort.by("id"));
        return warehouses.stream()
                .map(warehouse -> mapToDTO(warehouse, new WarehouseDTO()))
                .toList();
    }

    public WarehouseDTO get(final Integer id) {
        return warehouseRepository.findById(id)
                .map(warehouse -> mapToDTO(warehouse, new WarehouseDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final WarehouseDTO warehouseDTO) {
        final Warehouse warehouse = new Warehouse();
        mapToEntity(warehouseDTO, warehouse);
        return warehouseRepository.save(warehouse).getId();
    }

    public void update(final Integer id, final WarehouseDTO warehouseDTO) {
        final Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(warehouseDTO, warehouse);
        warehouseRepository.save(warehouse);
    }

    public void delete(final Integer id) {
        warehouseRepository.deleteById(id);
    }

    private WarehouseDTO mapToDTO(final Warehouse warehouse, final WarehouseDTO warehouseDTO) {
        warehouseDTO.setId(warehouse.getId());
        warehouseDTO.setName(warehouse.getName());
        warehouseDTO.setDescription(warehouse.getDescription());
        return warehouseDTO;
    }

    private Warehouse mapToEntity(final WarehouseDTO warehouseDTO, final Warehouse warehouse) {
        warehouse.setName(warehouseDTO.getName());
        warehouse.setDescription(warehouseDTO.getDescription());
        return warehouse;
    }

    public ReferencedWarning getReferencedWarning(final Integer id) {
        final ReferencedWarning referencedWarning = new ReferencedWarning();
        final Warehouse warehouse = warehouseRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        final Inventory warehouseInventory = inventoryRepository.findFirstByWarehouse(warehouse);
        if (warehouseInventory != null) {
            referencedWarning.setKey("warehouse.inventory.warehouse.referenced");
            referencedWarning.addParam(warehouseInventory.getId());
            return referencedWarning;
        }
        final InventoryTransaction warehouseInventoryTransaction = inventoryTransactionRepository.findFirstByWarehouse(warehouse);
        if (warehouseInventoryTransaction != null) {
            referencedWarning.setKey("warehouse.inventoryTransaction.warehouse.referenced");
            referencedWarning.addParam(warehouseInventoryTransaction.getId());
            return referencedWarning;
        }
        final TransferOrder fromWarehouseTransferOrder = transferOrderRepository.findFirstByFromWarehouse(warehouse);
        if (fromWarehouseTransferOrder != null) {
            referencedWarning.setKey("warehouse.transferOrder.fromWarehouse.referenced");
            referencedWarning.addParam(fromWarehouseTransferOrder.getId());
            return referencedWarning;
        }
        final TransferOrder toWarehouseTransferOrder = transferOrderRepository.findFirstByToWarehouse(warehouse);
        if (toWarehouseTransferOrder != null) {
            referencedWarning.setKey("warehouse.transferOrder.toWarehouse.referenced");
            referencedWarning.addParam(toWarehouseTransferOrder.getId());
            return referencedWarning;
        }
        return null;
    }

}
