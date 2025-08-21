package io.bootify.llm_tranining.service;

import io.bootify.llm_tranining.domain.Contract;
import io.bootify.llm_tranining.domain.Partner;
import io.bootify.llm_tranining.domain.PrProduct;
import io.bootify.llm_tranining.domain.ProjectedProduct;
import io.bootify.llm_tranining.model.PartnerDTO;
import io.bootify.llm_tranining.repos.ContractRepository;
import io.bootify.llm_tranining.repos.PartnerRepository;
import io.bootify.llm_tranining.repos.PrProductRepository;
import io.bootify.llm_tranining.repos.ProjectedProductRepository;
import io.bootify.llm_tranining.util.NotFoundException;
import io.bootify.llm_tranining.util.ReferencedWarning;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class PartnerService {

    private final PartnerRepository partnerRepository;
    private final ContractRepository contractRepository;
    private final ProjectedProductRepository projectedProductRepository;
    private final PrProductRepository prProductRepository;

    public PartnerService(final PartnerRepository partnerRepository,
            final ContractRepository contractRepository,
            final ProjectedProductRepository projectedProductRepository,
            final PrProductRepository prProductRepository) {
        this.partnerRepository = partnerRepository;
        this.contractRepository = contractRepository;
        this.projectedProductRepository = projectedProductRepository;
        this.prProductRepository = prProductRepository;
    }

    public List<PartnerDTO> findAll() {
        final List<Partner> partners = partnerRepository.findAll(Sort.by("id"));
        return partners.stream()
                .map(partner -> mapToDTO(partner, new PartnerDTO()))
                .toList();
    }

    public PartnerDTO get(final Integer id) {
        return partnerRepository.findById(id)
                .map(partner -> mapToDTO(partner, new PartnerDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final PartnerDTO partnerDTO) {
        final Partner partner = new Partner();
        mapToEntity(partnerDTO, partner);
        return partnerRepository.save(partner).getId();
    }

    public void update(final Integer id, final PartnerDTO partnerDTO) {
        final Partner partner = partnerRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(partnerDTO, partner);
        partnerRepository.save(partner);
    }

    public void delete(final Integer id) {
        partnerRepository.deleteById(id);
    }

    private PartnerDTO mapToDTO(final Partner partner, final PartnerDTO partnerDTO) {
        partnerDTO.setId(partner.getId());
        partnerDTO.setName(partner.getName());
        partnerDTO.setAddress(partner.getAddress());
        partnerDTO.setPhone(partner.getPhone());
        partnerDTO.setTaxCode(partner.getTaxCode());
        partnerDTO.setPartnerType(partner.getPartnerType());
        return partnerDTO;
    }

    private Partner mapToEntity(final PartnerDTO partnerDTO, final Partner partner) {
        partner.setName(partnerDTO.getName());
        partner.setAddress(partnerDTO.getAddress());
        partner.setPhone(partnerDTO.getPhone());
        partner.setTaxCode(partnerDTO.getTaxCode());
        partner.setPartnerType(partnerDTO.getPartnerType());
        return partner;
    }

    public ReferencedWarning getReferencedWarning(final Integer id) {
        final ReferencedWarning referencedWarning = new ReferencedWarning();
        final Partner partner = partnerRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        final Contract partnerContract = contractRepository.findFirstByPartner(partner);
        if (partnerContract != null) {
            referencedWarning.setKey("partner.contract.partner.referenced");
            referencedWarning.addParam(partnerContract.getId());
            return referencedWarning;
        }
        final ProjectedProduct partnerProjectedProduct = projectedProductRepository.findFirstByPartner(partner);
        if (partnerProjectedProduct != null) {
            referencedWarning.setKey("partner.projectedProduct.partner.referenced");
            referencedWarning.addParam(partnerProjectedProduct.getId());
            return referencedWarning;
        }
        final PrProduct partnerPrProduct = prProductRepository.findFirstByPartner(partner);
        if (partnerPrProduct != null) {
            referencedWarning.setKey("partner.prProduct.partner.referenced");
            referencedWarning.addParam(partnerPrProduct.getId());
            return referencedWarning;
        }
        return null;
    }

}
