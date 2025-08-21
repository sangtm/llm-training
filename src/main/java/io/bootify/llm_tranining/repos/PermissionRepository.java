package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.Permission;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PermissionRepository extends JpaRepository<Permission, Integer> {
}
