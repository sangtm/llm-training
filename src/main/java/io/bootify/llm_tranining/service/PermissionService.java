package io.bootify.llm_tranining.service;

import io.bootify.llm_tranining.domain.Permission;
import io.bootify.llm_tranining.domain.RoleHasPermission;
import io.bootify.llm_tranining.model.PermissionDTO;
import io.bootify.llm_tranining.repos.PermissionRepository;
import io.bootify.llm_tranining.repos.RoleHasPermissionRepository;
import io.bootify.llm_tranining.util.NotFoundException;
import io.bootify.llm_tranining.util.ReferencedWarning;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class PermissionService {

    private final PermissionRepository permissionRepository;
    private final RoleHasPermissionRepository roleHasPermissionRepository;

    public PermissionService(final PermissionRepository permissionRepository,
            final RoleHasPermissionRepository roleHasPermissionRepository) {
        this.permissionRepository = permissionRepository;
        this.roleHasPermissionRepository = roleHasPermissionRepository;
    }

    public List<PermissionDTO> findAll() {
        final List<Permission> permissions = permissionRepository.findAll(Sort.by("id"));
        return permissions.stream()
                .map(permission -> mapToDTO(permission, new PermissionDTO()))
                .toList();
    }

    public PermissionDTO get(final Integer id) {
        return permissionRepository.findById(id)
                .map(permission -> mapToDTO(permission, new PermissionDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final PermissionDTO permissionDTO) {
        final Permission permission = new Permission();
        mapToEntity(permissionDTO, permission);
        return permissionRepository.save(permission).getId();
    }

    public void update(final Integer id, final PermissionDTO permissionDTO) {
        final Permission permission = permissionRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(permissionDTO, permission);
        permissionRepository.save(permission);
    }

    public void delete(final Integer id) {
        permissionRepository.deleteById(id);
    }

    private PermissionDTO mapToDTO(final Permission permission, final PermissionDTO permissionDTO) {
        permissionDTO.setId(permission.getId());
        permissionDTO.setName(permission.getName());
        permissionDTO.setDescription(permission.getDescription());
        return permissionDTO;
    }

    private Permission mapToEntity(final PermissionDTO permissionDTO, final Permission permission) {
        permission.setName(permissionDTO.getName());
        permission.setDescription(permissionDTO.getDescription());
        return permission;
    }

    public ReferencedWarning getReferencedWarning(final Integer id) {
        final ReferencedWarning referencedWarning = new ReferencedWarning();
        final Permission permission = permissionRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        final RoleHasPermission permissionRoleHasPermission = roleHasPermissionRepository.findFirstByPermission(permission);
        if (permissionRoleHasPermission != null) {
            referencedWarning.setKey("permission.roleHasPermission.permission.referenced");
            referencedWarning.addParam(permissionRoleHasPermission.getId());
            return referencedWarning;
        }
        return null;
    }

}
