package io.bootify.llm_tranining.rest;

import io.bootify.llm_tranining.model.ProjectedProductDTO;
import io.bootify.llm_tranining.service.ProjectedProductService;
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
@RequestMapping(value = "/api/projectedProducts", produces = MediaType.APPLICATION_JSON_VALUE)
public class ProjectedProductResource {

    private final ProjectedProductService projectedProductService;

    public ProjectedProductResource(final ProjectedProductService projectedProductService) {
        this.projectedProductService = projectedProductService;
    }

    @GetMapping
    public ResponseEntity<List<ProjectedProductDTO>> getAllProjectedProducts() {
        return ResponseEntity.ok(projectedProductService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectedProductDTO> getProjectedProduct(
            @PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(projectedProductService.get(id));
    }

    @PostMapping
    public ResponseEntity<Integer> createProjectedProduct(
            @RequestBody @Valid final ProjectedProductDTO projectedProductDTO) {
        final Integer createdId = projectedProductService.create(projectedProductDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Integer> updateProjectedProduct(
            @PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final ProjectedProductDTO projectedProductDTO) {
        projectedProductService.update(id, projectedProductDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProjectedProduct(
            @PathVariable(name = "id") final Integer id) {
        projectedProductService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
