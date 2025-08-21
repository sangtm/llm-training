package io.bootify.llm_tranining.service;

import io.bootify.llm_tranining.domain.Inventory;
import io.bootify.llm_tranining.domain.ProductLot;
import io.bootify.llm_tranining.domain.Warehouse;
import io.bootify.llm_tranining.model.InventoryDTO;
import io.bootify.llm_tranining.repos.InventoryRepository;
import io.bootify.llm_tranining.repos.ProductLotRepository;
import io.bootify.llm_tranining.repos.WarehouseRepository;
import io.bootify.llm_tranining.util.NotFoundException;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;
    private final WarehouseRepository warehouseRepository;
    private final ProductLotRepository productLotRepository;

    public InventoryService(final InventoryRepository inventoryRepository,
            final WarehouseRepository warehouseRepository,
            final ProductLotRepository productLotRepository) {
        this.inventoryRepository = inventoryRepository;
        this.warehouseRepository = warehouseRepository;
        this.productLotRepository = productLotRepository;
    }

    public List<InventoryDTO> findAll() {
        final List<Inventory> inventories = inventoryRepository.findAll(Sort.by("id"));
        return inventories.stream()
                .map(inventory -> mapToDTO(inventory, new InventoryDTO()))
                .toList();
    }

    public InventoryDTO get(final Integer id) {
        return inventoryRepository.findById(id)
                .map(inventory -> mapToDTO(inventory, new InventoryDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final InventoryDTO inventoryDTO) {
        final Inventory inventory = new Inventory();
        mapToEntity(inventoryDTO, inventory);
        return inventoryRepository.save(inventory).getId();
    }

    public void update(final Integer id, final InventoryDTO inventoryDTO) {
        final Inventory inventory = inventoryRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(inventoryDTO, inventory);
        inventoryRepository.save(inventory);
    }

    public void delete(final Integer id) {
        inventoryRepository.deleteById(id);
    }

    private InventoryDTO mapToDTO(final Inventory inventory, final InventoryDTO inventoryDTO) {
        inventoryDTO.setId(inventory.getId());
        inventoryDTO.setRemainQuantity(inventory.getRemainQuantity());
        inventoryDTO.setWarehouse(inventory.getWarehouse() == null ? null : inventory.getWarehouse().getId());
        inventoryDTO.setProductLot(inventory.getProductLot() == null ? null : inventory.getProductLot().getId());
        return inventoryDTO;
    }

    private Inventory mapToEntity(final InventoryDTO inventoryDTO, final Inventory inventory) {
        inventory.setRemainQuantity(inventoryDTO.getRemainQuantity());
        final Warehouse warehouse = inventoryDTO.getWarehouse() == null ? null : warehouseRepository.findById(inventoryDTO.getWarehouse())
                .orElseThrow(() -> new NotFoundException("warehouse not found"));
        inventory.setWarehouse(warehouse);
        final ProductLot productLot = inventoryDTO.getProductLot() == null ? null : productLotRepository.findById(inventoryDTO.getProductLot())
                .orElseThrow(() -> new NotFoundException("productLot not found"));
        inventory.setProductLot(productLot);
        return inventory;
    }

}
