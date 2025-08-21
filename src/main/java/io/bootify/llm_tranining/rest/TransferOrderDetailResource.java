package io.bootify.llm_tranining.rest;

import io.bootify.llm_tranining.model.TransferOrderDetailDTO;
import io.bootify.llm_tranining.service.TransferOrderDetailService;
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
@RequestMapping(value = "/api/transferOrderDetails", produces = MediaType.APPLICATION_JSON_VALUE)
public class TransferOrderDetailResource {

    private final TransferOrderDetailService transferOrderDetailService;

    public TransferOrderDetailResource(
            final TransferOrderDetailService transferOrderDetailService) {
        this.transferOrderDetailService = transferOrderDetailService;
    }

    @GetMapping
    public ResponseEntity<List<TransferOrderDetailDTO>> getAllTransferOrderDetails() {
        return ResponseEntity.ok(transferOrderDetailService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransferOrderDetailDTO> getTransferOrderDetail(
            @PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(transferOrderDetailService.get(id));
    }

    @PostMapping
    public ResponseEntity<Integer> createTransferOrderDetail(
            @RequestBody @Valid final TransferOrderDetailDTO transferOrderDetailDTO) {
        final Integer createdId = transferOrderDetailService.create(transferOrderDetailDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Integer> updateTransferOrderDetail(
            @PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final TransferOrderDetailDTO transferOrderDetailDTO) {
        transferOrderDetailService.update(id, transferOrderDetailDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransferOrderDetail(
            @PathVariable(name = "id") final Integer id) {
        transferOrderDetailService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
