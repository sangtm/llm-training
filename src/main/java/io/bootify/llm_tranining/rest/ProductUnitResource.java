package io.bootify.llm_tranining.rest;

import io.bootify.llm_tranining.model.ProductUnitDTO;
import io.bootify.llm_tranining.service.ProductUnitService;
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
@RequestMapping(value = "/api/productUnits", produces = MediaType.APPLICATION_JSON_VALUE)
public class ProductUnitResource {

    private final ProductUnitService productUnitService;

    public ProductUnitResource(final ProductUnitService productUnitService) {
        this.productUnitService = productUnitService;
    }

    @GetMapping
    public ResponseEntity<List<ProductUnitDTO>> getAllProductUnits() {
        return ResponseEntity.ok(productUnitService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductUnitDTO> getProductUnit(
            @PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(productUnitService.get(id));
    }

    @PostMapping
    public ResponseEntity<Integer> createProductUnit(
            @RequestBody @Valid final ProductUnitDTO productUnitDTO) {
        final Integer createdId = productUnitService.create(productUnitDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Integer> updateProductUnit(@PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final ProductUnitDTO productUnitDTO) {
        productUnitService.update(id, productUnitDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductUnit(@PathVariable(name = "id") final Integer id) {
        final ReferencedWarning referencedWarning = productUnitService.getReferencedWarning(id);
        if (referencedWarning != null) {
            throw new ReferencedException(referencedWarning);
        }
        productUnitService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
