package io.bootify.llm_tranining.rest;

import io.bootify.llm_tranining.model.PrProductDTO;
import io.bootify.llm_tranining.service.PrProductService;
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
@RequestMapping(value = "/api/prProducts", produces = MediaType.APPLICATION_JSON_VALUE)
public class PrProductResource {

    private final PrProductService prProductService;

    public PrProductResource(final PrProductService prProductService) {
        this.prProductService = prProductService;
    }

    @GetMapping
    public ResponseEntity<List<PrProductDTO>> getAllPrProducts() {
        return ResponseEntity.ok(prProductService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PrProductDTO> getPrProduct(@PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(prProductService.get(id));
    }

    @PostMapping
    public ResponseEntity<Integer> createPrProduct(
            @RequestBody @Valid final PrProductDTO prProductDTO) {
        final Integer createdId = prProductService.create(prProductDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Integer> updatePrProduct(@PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final PrProductDTO prProductDTO) {
        prProductService.update(id, prProductDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePrProduct(@PathVariable(name = "id") final Integer id) {
        prProductService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
