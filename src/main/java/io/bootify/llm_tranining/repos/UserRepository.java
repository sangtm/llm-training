package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.Role;
import io.bootify.llm_tranining.domain.Team;
import io.bootify.llm_tranining.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User, Integer> {

    User findFirstByTeam(Team team);

    User findFirstByRole(Role role);

}
