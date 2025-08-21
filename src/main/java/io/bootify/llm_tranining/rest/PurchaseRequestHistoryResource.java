package io.bootify.llm_tranining.rest;

import io.bootify.llm_tranining.model.PurchaseRequestHistoryDTO;
import io.bootify.llm_tranining.service.PurchaseRequestHistoryService;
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
@RequestMapping(value = "/api/purchaseRequestHistories", produces = MediaType.APPLICATION_JSON_VALUE)
public class PurchaseRequestHistoryResource {

    private final PurchaseRequestHistoryService purchaseRequestHistoryService;

    public PurchaseRequestHistoryResource(
            final PurchaseRequestHistoryService purchaseRequestHistoryService) {
        this.purchaseRequestHistoryService = purchaseRequestHistoryService;
    }

    @GetMapping
    public ResponseEntity<List<PurchaseRequestHistoryDTO>> getAllPurchaseRequestHistories() {
        return ResponseEntity.ok(purchaseRequestHistoryService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PurchaseRequestHistoryDTO> getPurchaseRequestHistory(
            @PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(purchaseRequestHistoryService.get(id));
    }

    @PostMapping
    public ResponseEntity<Integer> createPurchaseRequestHistory(
            @RequestBody @Valid final PurchaseRequestHistoryDTO purchaseRequestHistoryDTO) {
        final Integer createdId = purchaseRequestHistoryService.create(purchaseRequestHistoryDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Integer> updatePurchaseRequestHistory(
            @PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final PurchaseRequestHistoryDTO purchaseRequestHistoryDTO) {
        purchaseRequestHistoryService.update(id, purchaseRequestHistoryDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePurchaseRequestHistory(
            @PathVariable(name = "id") final Integer id) {
        purchaseRequestHistoryService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
