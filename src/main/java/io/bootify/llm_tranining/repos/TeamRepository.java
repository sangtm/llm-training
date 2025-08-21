package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.Team;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TeamRepository extends JpaRepository<Team, Integer> {
}
