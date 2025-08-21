package io.bootify.llm_tranining.rest;

import io.bootify.llm_tranining.model.ProductLotDTO;
import io.bootify.llm_tranining.service.ProductLotService;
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
@RequestMapping(value = "/api/productLots", produces = MediaType.APPLICATION_JSON_VALUE)
public class ProductLotResource {

    private final ProductLotService productLotService;

    public ProductLotResource(final ProductLotService productLotService) {
        this.productLotService = productLotService;
    }

    @GetMapping
    public ResponseEntity<List<ProductLotDTO>> getAllProductLots() {
        return ResponseEntity.ok(productLotService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductLotDTO> getProductLot(
            @PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(productLotService.get(id));
    }

    @PostMapping
    public ResponseEntity<Integer> createProductLot(
            @RequestBody @Valid final ProductLotDTO productLotDTO) {
        final Integer createdId = productLotService.create(productLotDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Integer> updateProductLot(@PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final ProductLotDTO productLotDTO) {
        productLotService.update(id, productLotDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductLot(@PathVariable(name = "id") final Integer id) {
        final ReferencedWarning referencedWarning = productLotService.getReferencedWarning(id);
        if (referencedWarning != null) {
            throw new ReferencedException(referencedWarning);
        }
        productLotService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
