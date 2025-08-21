package io.bootify.llm_tranining.rest;

import io.bootify.llm_tranining.model.PurchaseRequestDTO;
import io.bootify.llm_tranining.service.PurchaseRequestService;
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
@RequestMapping(value = "/api/purchaseRequests", produces = MediaType.APPLICATION_JSON_VALUE)
public class PurchaseRequestResource {

    private final PurchaseRequestService purchaseRequestService;

    public PurchaseRequestResource(final PurchaseRequestService purchaseRequestService) {
        this.purchaseRequestService = purchaseRequestService;
    }

    @GetMapping
    public ResponseEntity<List<PurchaseRequestDTO>> getAllPurchaseRequests() {
        return ResponseEntity.ok(purchaseRequestService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PurchaseRequestDTO> getPurchaseRequest(
            @PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(purchaseRequestService.get(id));
    }

    @PostMapping
    public ResponseEntity<Integer> createPurchaseRequest(
            @RequestBody @Valid final PurchaseRequestDTO purchaseRequestDTO) {
        final Integer createdId = purchaseRequestService.create(purchaseRequestDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Integer> updatePurchaseRequest(
            @PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final PurchaseRequestDTO purchaseRequestDTO) {
        purchaseRequestService.update(id, purchaseRequestDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePurchaseRequest(@PathVariable(name = "id") final Integer id) {
        final ReferencedWarning referencedWarning = purchaseRequestService.getReferencedWarning(id);
        if (referencedWarning != null) {
            throw new ReferencedException(referencedWarning);
        }
        purchaseRequestService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
