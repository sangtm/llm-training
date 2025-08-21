package io.bootify.llm_tranining.rest;

import io.bootify.llm_tranining.model.InventoryDTO;
import io.bootify.llm_tranining.service.InventoryService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping(value = "/api/inventories", produces = MediaType.APPLICATION_JSON_VALUE)
public class InventoryResource {

    private final InventoryService inventoryService;

    public InventoryResource(final InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping
    public ResponseEntity<List<InventoryDTO>> getAllInventories() {
        return ResponseEntity.ok(inventoryService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InventoryDTO> getInventory(@PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(inventoryService.get(id));
    }

    @PostMapping
    public ResponseEntity<Integer> createInventory(
            @RequestBody @Valid final InventoryDTO inventoryDTO) {
        final Integer createdId = inventoryService.create(inventoryDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Integer> updateInventory(@PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final InventoryDTO inventoryDTO) {
        inventoryService.update(id, inventoryDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInventory(@PathVariable(name = "id") final Integer id) {
        inventoryService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
