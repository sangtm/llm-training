package io.bootify.llm_tranining.service;

import io.bootify.llm_tranining.domain.Contract;
import io.bootify.llm_tranining.domain.PrProduct;
import io.bootify.llm_tranining.domain.PurchaseRequest;
import io.bootify.llm_tranining.domain.PurchaseRequestHistory;
import io.bootify.llm_tranining.model.PurchaseRequestDTO;
import io.bootify.llm_tranining.repos.ContractRepository;
import io.bootify.llm_tranining.repos.PrProductRepository;
import io.bootify.llm_tranining.repos.PurchaseRequestHistoryRepository;
import io.bootify.llm_tranining.repos.PurchaseRequestRepository;
import io.bootify.llm_tranining.util.NotFoundException;
import io.bootify.llm_tranining.util.ReferencedWarning;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class PurchaseRequestService {

    private final PurchaseRequestRepository purchaseRequestRepository;
    private final ContractRepository contractRepository;
    private final PrProductRepository prProductRepository;
    private final PurchaseRequestHistoryRepository purchaseRequestHistoryRepository;

    public PurchaseRequestService(final PurchaseRequestRepository purchaseRequestRepository,
            final ContractRepository contractRepository,
            final PrProductRepository prProductRepository,
            final PurchaseRequestHistoryRepository purchaseRequestHistoryRepository) {
        this.purchaseRequestRepository = purchaseRequestRepository;
        this.contractRepository = contractRepository;
        this.prProductRepository = prProductRepository;
        this.purchaseRequestHistoryRepository = purchaseRequestHistoryRepository;
    }

    public List<PurchaseRequestDTO> findAll() {
        final List<PurchaseRequest> purchaseRequests = purchaseRequestRepository.findAll(Sort.by("id"));
        return purchaseRequests.stream()
                .map(purchaseRequest -> mapToDTO(purchaseRequest, new PurchaseRequestDTO()))
                .toList();
    }

    public PurchaseRequestDTO get(final Integer id) {
        return purchaseRequestRepository.findById(id)
                .map(purchaseRequest -> mapToDTO(purchaseRequest, new PurchaseRequestDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final PurchaseRequestDTO purchaseRequestDTO) {
        final PurchaseRequest purchaseRequest = new PurchaseRequest();
        mapToEntity(purchaseRequestDTO, purchaseRequest);
        return purchaseRequestRepository.save(purchaseRequest).getId();
    }

    public void update(final Integer id, final PurchaseRequestDTO purchaseRequestDTO) {
        final PurchaseRequest purchaseRequest = purchaseRequestRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(purchaseRequestDTO, purchaseRequest);
        purchaseRequestRepository.save(purchaseRequest);
    }

    public void delete(final Integer id) {
        purchaseRequestRepository.deleteById(id);
    }

    private PurchaseRequestDTO mapToDTO(final PurchaseRequest purchaseRequest,
            final PurchaseRequestDTO purchaseRequestDTO) {
        purchaseRequestDTO.setId(purchaseRequest.getId());
        purchaseRequestDTO.setStatus(purchaseRequest.getStatus());
        purchaseRequestDTO.setDescription(purchaseRequest.getDescription());
        purchaseRequestDTO.setProjectId(purchaseRequest.getProjectId());
        return purchaseRequestDTO;
    }

    private PurchaseRequest mapToEntity(final PurchaseRequestDTO purchaseRequestDTO,
            final PurchaseRequest purchaseRequest) {
        purchaseRequest.setStatus(purchaseRequestDTO.getStatus());
        purchaseRequest.setDescription(purchaseRequestDTO.getDescription());
        purchaseRequest.setProjectId(purchaseRequestDTO.getProjectId());
        return purchaseRequest;
    }

    public ReferencedWarning getReferencedWarning(final Integer id) {
        final ReferencedWarning referencedWarning = new ReferencedWarning();
        final PurchaseRequest purchaseRequest = purchaseRequestRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        final Contract purchaseRequestContract = contractRepository.findFirstByPurchaseRequest(purchaseRequest);
        if (purchaseRequestContract != null) {
            referencedWarning.setKey("purchaseRequest.contract.purchaseRequest.referenced");
            referencedWarning.addParam(purchaseRequestContract.getId());
            return referencedWarning;
        }
        final PrProduct purchaseRequestPrProduct = prProductRepository.findFirstByPurchaseRequest(purchaseRequest);
        if (purchaseRequestPrProduct != null) {
            referencedWarning.setKey("purchaseRequest.prProduct.purchaseRequest.referenced");
            referencedWarning.addParam(purchaseRequestPrProduct.getId());
            return referencedWarning;
        }
        final PurchaseRequestHistory purchaseRequestPurchaseRequestHistory = purchaseRequestHistoryRepository.findFirstByPurchaseRequest(purchaseRequest);
        if (purchaseRequestPurchaseRequestHistory != null) {
            referencedWarning.setKey("purchaseRequest.purchaseRequestHistory.purchaseRequest.referenced");
            referencedWarning.addParam(purchaseRequestPurchaseRequestHistory.getId());
            return referencedWarning;
        }
        return null;
    }

}
