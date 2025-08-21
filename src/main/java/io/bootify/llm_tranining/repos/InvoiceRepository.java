package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;


public interface InvoiceRepository extends JpaRepository<Invoice, Integer> {
}
