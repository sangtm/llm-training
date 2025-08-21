package io.bootify.llm_tranining.service;

import io.bootify.llm_tranining.domain.Contract;
import io.bootify.llm_tranining.domain.Invoice;
import io.bootify.llm_tranining.model.InvoiceDTO;
import io.bootify.llm_tranining.repos.ContractRepository;
import io.bootify.llm_tranining.repos.InvoiceRepository;
import io.bootify.llm_tranining.util.NotFoundException;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final ContractRepository contractRepository;

    public InvoiceService(final InvoiceRepository invoiceRepository,
            final ContractRepository contractRepository) {
        this.invoiceRepository = invoiceRepository;
        this.contractRepository = contractRepository;
    }

    public List<InvoiceDTO> findAll() {
        final List<Invoice> invoices = invoiceRepository.findAll(Sort.by("id"));
        return invoices.stream()
                .map(invoice -> mapToDTO(invoice, new InvoiceDTO()))
                .toList();
    }

    public InvoiceDTO get(final Integer id) {
        return invoiceRepository.findById(id)
                .map(invoice -> mapToDTO(invoice, new InvoiceDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final InvoiceDTO invoiceDTO) {
        final Invoice invoice = new Invoice();
        mapToEntity(invoiceDTO, invoice);
        return invoiceRepository.save(invoice).getId();
    }

    public void update(final Integer id, final InvoiceDTO invoiceDTO) {
        final Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(invoiceDTO, invoice);
        invoiceRepository.save(invoice);
    }

    public void delete(final Integer id) {
        invoiceRepository.deleteById(id);
    }

    private InvoiceDTO mapToDTO(final Invoice invoice, final InvoiceDTO invoiceDTO) {
        invoiceDTO.setId(invoice.getId());
        invoiceDTO.setCode(invoice.getCode());
        invoiceDTO.setDescription(invoice.getDescription());
        invoiceDTO.setContract(invoice.getContract() == null ? null : invoice.getContract().getId());
        return invoiceDTO;
    }

    private Invoice mapToEntity(final InvoiceDTO invoiceDTO, final Invoice invoice) {
        invoice.setCode(invoiceDTO.getCode());
        invoice.setDescription(invoiceDTO.getDescription());
        final Contract contract = invoiceDTO.getContract() == null ? null : contractRepository.findById(invoiceDTO.getContract())
                .orElseThrow(() -> new NotFoundException("contract not found"));
        invoice.setContract(contract);
        return invoice;
    }

}
