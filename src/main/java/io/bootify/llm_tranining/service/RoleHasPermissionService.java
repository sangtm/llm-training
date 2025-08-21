package io.bootify.llm_tranining.service;

import io.bootify.llm_tranining.domain.Permission;
import io.bootify.llm_tranining.domain.Role;
import io.bootify.llm_tranining.domain.RoleHasPermission;
import io.bootify.llm_tranining.model.RoleHasPermissionDTO;
import io.bootify.llm_tranining.repos.PermissionRepository;
import io.bootify.llm_tranining.repos.RoleHasPermissionRepository;
import io.bootify.llm_tranining.repos.RoleRepository;
import io.bootify.llm_tranining.util.NotFoundException;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class RoleHasPermissionService {

    private final RoleHasPermissionRepository roleHasPermissionRepository;
    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    public RoleHasPermissionService(final RoleHasPermissionRepository roleHasPermissionRepository,
            final RoleRepository roleRepository, final PermissionRepository permissionRepository) {
        this.roleHasPermissionRepository = roleHasPermissionRepository;
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
    }

    public List<RoleHasPermissionDTO> findAll() {
        final List<RoleHasPermission> roleHasPermissions = roleHasPermissionRepository.findAll(Sort.by("id"));
        return roleHasPermissions.stream()
                .map(roleHasPermission -> mapToDTO(roleHasPermission, new RoleHasPermissionDTO()))
                .toList();
    }

    public RoleHasPermissionDTO get(final Integer id) {
        return roleHasPermissionRepository.findById(id)
                .map(roleHasPermission -> mapToDTO(roleHasPermission, new RoleHasPermissionDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final RoleHasPermissionDTO roleHasPermissionDTO) {
        final RoleHasPermission roleHasPermission = new RoleHasPermission();
        mapToEntity(roleHasPermissionDTO, roleHasPermission);
        return roleHasPermissionRepository.save(roleHasPermission).getId();
    }

    public void update(final Integer id, final RoleHasPermissionDTO roleHasPermissionDTO) {
        final RoleHasPermission roleHasPermission = roleHasPermissionRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(roleHasPermissionDTO, roleHasPermission);
        roleHasPermissionRepository.save(roleHasPermission);
    }

    public void delete(final Integer id) {
        roleHasPermissionRepository.deleteById(id);
    }

    private RoleHasPermissionDTO mapToDTO(final RoleHasPermission roleHasPermission,
            final RoleHasPermissionDTO roleHasPermissionDTO) {
        roleHasPermissionDTO.setId(roleHasPermission.getId());
        roleHasPermissionDTO.setRole(roleHasPermission.getRole() == null ? null : roleHasPermission.getRole().getId());
        roleHasPermissionDTO.setPermission(roleHasPermission.getPermission() == null ? null : roleHasPermission.getPermission().getId());
        return roleHasPermissionDTO;
    }

    private RoleHasPermission mapToEntity(final RoleHasPermissionDTO roleHasPermissionDTO,
            final RoleHasPermission roleHasPermission) {
        final Role role = roleHasPermissionDTO.getRole() == null ? null : roleRepository.findById(roleHasPermissionDTO.getRole())
                .orElseThrow(() -> new NotFoundException("role not found"));
        roleHasPermission.setRole(role);
        final Permission permission = roleHasPermissionDTO.getPermission() == null ? null : permissionRepository.findById(roleHasPermissionDTO.getPermission())
                .orElseThrow(() -> new NotFoundException("permission not found"));
        roleHasPermission.setPermission(permission);
        return roleHasPermission;
    }

}
