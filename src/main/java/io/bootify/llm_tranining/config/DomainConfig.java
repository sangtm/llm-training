package io.bootify.llm_tranining.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;


@Configuration
@EntityScan("io.bootify.llm_tranining.domain")
@EnableJpaRepositories("io.bootify.llm_tranining.repos")
@EnableTransactionManagement
public class DomainConfig {
}
