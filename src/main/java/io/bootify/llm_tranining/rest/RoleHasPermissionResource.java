package io.bootify.llm_tranining.rest;

import io.bootify.llm_tranining.model.RoleHasPermissionDTO;
import io.bootify.llm_tranining.service.RoleHasPermissionService;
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
@RequestMapping(value = "/api/roleHasPermissions", produces = MediaType.APPLICATION_JSON_VALUE)
public class RoleHasPermissionResource {

    private final RoleHasPermissionService roleHasPermissionService;

    public RoleHasPermissionResource(final RoleHasPermissionService roleHasPermissionService) {
        this.roleHasPermissionService = roleHasPermissionService;
    }

    @GetMapping
    public ResponseEntity<List<RoleHasPermissionDTO>> getAllRoleHasPermissions() {
        return ResponseEntity.ok(roleHasPermissionService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoleHasPermissionDTO> getRoleHasPermission(
            @PathVariable(name = "id") final Integer id) {
        return ResponseEntity.ok(roleHasPermissionService.get(id));
    }

    @PostMapping
    public ResponseEntity<Integer> createRoleHasPermission(
            @RequestBody @Valid final RoleHasPermissionDTO roleHasPermissionDTO) {
        final Integer createdId = roleHasPermissionService.create(roleHasPermissionDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Integer> updateRoleHasPermission(
            @PathVariable(name = "id") final Integer id,
            @RequestBody @Valid final RoleHasPermissionDTO roleHasPermissionDTO) {
        roleHasPermissionService.update(id, roleHasPermissionDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoleHasPermission(
            @PathVariable(name = "id") final Integer id) {
        roleHasPermissionService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
