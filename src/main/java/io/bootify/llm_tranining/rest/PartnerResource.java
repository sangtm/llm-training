package io.bootify.llm_tranining.rest;

import io.bootify.llm_tranining.model.PartnerDTO;
import io.bootify.llm_tranining.service.PartnerService;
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
@RequestMapping(value = "/api/partners", produces = MediaType.APPLICATION_JSON_VALUE)
public class PartnerResource {

    private final PartnerService partnerService;

    public PartnerResource(final PartnerService partnerService) {
        this.partnerService = partnerService;
    }

    @GetMapping
    public ResponseEntity<List<PartnerDTO>> getAllPartners() {
        return ResponseEntity.ok(partnerService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PartnerDTO> getPartner(@PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(partnerService.get(id));
    }

    @PostMapping
    public ResponseEntity<Integer> createPartner(@RequestBody @Valid final PartnerDTO partnerDTO) {
        final Integer createdId = partnerService.create(partnerDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Integer> updatePartner(@PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final PartnerDTO partnerDTO) {
        partnerService.update(id, partnerDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePartner(@PathVariable(name = "id") final Integer id) {
        final ReferencedWarning referencedWarning = partnerService.getReferencedWarning(id);
        if (referencedWarning != null) {
            throw new ReferencedException(referencedWarning);
        }
        partnerService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
