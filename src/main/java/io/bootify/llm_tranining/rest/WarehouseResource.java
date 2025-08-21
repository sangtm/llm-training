package io.bootify.llm_tranining.rest;

import io.bootify.llm_tranining.model.WarehouseDTO;
import io.bootify.llm_tranining.service.WarehouseService;
import io.bootify.llm_tranining.util.ReferencedException;
import io.bootify.llm_tranining.util.ReferencedWarning;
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
@RequestMapping(value = "/api/warehouses", produces = MediaType.APPLICATION_JSON_VALUE)
public class WarehouseResource {

    private final WarehouseService warehouseService;

    public WarehouseResource(final WarehouseService warehouseService) {
        this.warehouseService = warehouseService;
    }

    @GetMapping
    public ResponseEntity<List<WarehouseDTO>> getAllWarehouses() {
        return ResponseEntity.ok(warehouseService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WarehouseDTO> getWarehouse(@PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(warehouseService.get(id));
    }

    @PostMapping
    public ResponseEntity<Integer> createWarehouse(
            @RequestBody @Valid final WarehouseDTO warehouseDTO) {
        final Integer createdId = warehouseService.create(warehouseDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Integer> updateWarehouse(@PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final WarehouseDTO warehouseDTO) {
        warehouseService.update(id, warehouseDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWarehouse(@PathVariable(name = "id") final Integer id) {
        final ReferencedWarning referencedWarning = warehouseService.getReferencedWarning(id);
        if (referencedWarning != null) {
            throw new ReferencedException(referencedWarning);
        }
        warehouseService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
