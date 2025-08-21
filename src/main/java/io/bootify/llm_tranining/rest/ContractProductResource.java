package io.bootify.llm_tranining.rest;

import io.bootify.llm_tranining.model.ContractProductDTO;
import io.bootify.llm_tranining.service.ContractProductService;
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
@RequestMapping(value = "/api/contractProducts", produces = MediaType.APPLICATION_JSON_VALUE)
public class ContractProductResource {

    private final ContractProductService contractProductService;

    public ContractProductResource(final ContractProductService contractProductService) {
        this.contractProductService = contractProductService;
    }

    @GetMapping
    public ResponseEntity<List<ContractProductDTO>> getAllContractProducts() {
        return ResponseEntity.ok(contractProductService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContractProductDTO> getContractProduct(
            @PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(contractProductService.get(id));
    }

    @PostMapping
    public ResponseEntity<Integer> createContractProduct(
            @RequestBody @Valid final ContractProductDTO contractProductDTO) {
        final Integer createdId = contractProductService.create(contractProductDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Integer> updateContractProduct(
            @PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final ContractProductDTO contractProductDTO) {
        contractProductService.update(id, contractProductDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContractProduct(@PathVariable(name = "id") final Integer id) {
        contractProductService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
