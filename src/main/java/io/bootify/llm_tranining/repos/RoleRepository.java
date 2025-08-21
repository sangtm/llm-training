package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.Role;
import org.springframework.data.jpa.repository.JpaRepository;


public interface RoleRepository extends JpaRepository<Role, Integer> {
}
