package io.bootify.llm_tranining.service;

import io.bootify.llm_tranining.domain.Role;
import io.bootify.llm_tranining.domain.RoleHasPermission;
import io.bootify.llm_tranining.domain.User;
import io.bootify.llm_tranining.model.RoleDTO;
import io.bootify.llm_tranining.repos.RoleHasPermissionRepository;
import io.bootify.llm_tranining.repos.RoleRepository;
import io.bootify.llm_tranining.repos.UserRepository;
import io.bootify.llm_tranining.util.NotFoundException;
import io.bootify.llm_tranining.util.ReferencedWarning;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class RoleService {

    private final RoleRepository roleRepository;
    private final RoleHasPermissionRepository roleHasPermissionRepository;
    private final UserRepository userRepository;

    public RoleService(final RoleRepository roleRepository,
            final RoleHasPermissionRepository roleHasPermissionRepository,
            final UserRepository userRepository) {
        this.roleRepository = roleRepository;
        this.roleHasPermissionRepository = roleHasPermissionRepository;
        this.userRepository = userRepository;
    }

    public List<RoleDTO> findAll() {
        final List<Role> roles = roleRepository.findAll(Sort.by("id"));
        return roles.stream()
                .map(role -> mapToDTO(role, new RoleDTO()))
                .toList();
    }

    public RoleDTO get(final Integer id) {
        return roleRepository.findById(id)
                .map(role -> mapToDTO(role, new RoleDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final RoleDTO roleDTO) {
        final Role role = new Role();
        mapToEntity(roleDTO, role);
        return roleRepository.save(role).getId();
    }

    public void update(final Integer id, final RoleDTO roleDTO) {
        final Role role = roleRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(roleDTO, role);
        roleRepository.save(role);
    }

    public void delete(final Integer id) {
        roleRepository.deleteById(id);
    }

    private RoleDTO mapToDTO(final Role role, final RoleDTO roleDTO) {
        roleDTO.setId(role.getId());
        roleDTO.setName(role.getName());
        roleDTO.setDescription(role.getDescription());
        return roleDTO;
    }

    private Role mapToEntity(final RoleDTO roleDTO, final Role role) {
        role.setName(roleDTO.getName());
        role.setDescription(roleDTO.getDescription());
        return role;
    }

    public ReferencedWarning getReferencedWarning(final Integer id) {
        final ReferencedWarning referencedWarning = new ReferencedWarning();
        final Role role = roleRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        final RoleHasPermission roleRoleHasPermission = roleHasPermissionRepository.findFirstByRole(role);
        if (roleRoleHasPermission != null) {
            referencedWarning.setKey("role.roleHasPermission.role.referenced");
            referencedWarning.addParam(roleRoleHasPermission.getId());
            return referencedWarning;
        }
        final User roleUser = userRepository.findFirstByRole(role);
        if (roleUser != null) {
            referencedWarning.setKey("role.user.role.referenced");
            referencedWarning.addParam(roleUser.getId());
            return referencedWarning;
        }
        return null;
    }

}
