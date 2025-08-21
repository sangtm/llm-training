package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.Permission;
import io.bootify.llm_tranining.domain.Role;
import io.bootify.llm_tranining.domain.RoleHasPermission;
import org.springframework.data.jpa.repository.JpaRepository;


public interface RoleHasPermissionRepository extends JpaRepository<RoleHasPermission, Integer> {

    RoleHasPermission findFirstByRole(Role role);

    RoleHasPermission findFirstByPermission(Permission permission);

}
