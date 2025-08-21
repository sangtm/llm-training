package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.Partner;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PartnerRepository extends JpaRepository<Partner, Integer> {
}
