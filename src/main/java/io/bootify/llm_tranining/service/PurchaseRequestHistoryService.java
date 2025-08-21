package io.bootify.llm_tranining.service;

import io.bootify.llm_tranining.domain.PurchaseRequest;
import io.bootify.llm_tranining.domain.PurchaseRequestHistory;
import io.bootify.llm_tranining.model.PurchaseRequestHistoryDTO;
import io.bootify.llm_tranining.repos.PurchaseRequestHistoryRepository;
import io.bootify.llm_tranining.repos.PurchaseRequestRepository;
import io.bootify.llm_tranining.util.NotFoundException;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class PurchaseRequestHistoryService {

    private final PurchaseRequestHistoryRepository purchaseRequestHistoryRepository;
    private final PurchaseRequestRepository purchaseRequestRepository;

    public PurchaseRequestHistoryService(
            final PurchaseRequestHistoryRepository purchaseRequestHistoryRepository,
            final PurchaseRequestRepository purchaseRequestRepository) {
        this.purchaseRequestHistoryRepository = purchaseRequestHistoryRepository;
        this.purchaseRequestRepository = purchaseRequestRepository;
    }

    public List<PurchaseRequestHistoryDTO> findAll() {
        final List<PurchaseRequestHistory> purchaseRequestHistories = purchaseRequestHistoryRepository.findAll(Sort.by("id"));
        return purchaseRequestHistories.stream()
                .map(purchaseRequestHistory -> mapToDTO(purchaseRequestHistory, new PurchaseRequestHistoryDTO()))
                .toList();
    }

    public PurchaseRequestHistoryDTO get(final Integer id) {
        return purchaseRequestHistoryRepository.findById(id)
                .map(purchaseRequestHistory -> mapToDTO(purchaseRequestHistory, new PurchaseRequestHistoryDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final PurchaseRequestHistoryDTO purchaseRequestHistoryDTO) {
        final PurchaseRequestHistory purchaseRequestHistory = new PurchaseRequestHistory();
        mapToEntity(purchaseRequestHistoryDTO, purchaseRequestHistory);
        return purchaseRequestHistoryRepository.save(purchaseRequestHistory).getId();
    }

    public void update(final Integer id,
            final PurchaseRequestHistoryDTO purchaseRequestHistoryDTO) {
        final PurchaseRequestHistory purchaseRequestHistory = purchaseRequestHistoryRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(purchaseRequestHistoryDTO, purchaseRequestHistory);
        purchaseRequestHistoryRepository.save(purchaseRequestHistory);
    }

    public void delete(final Integer id) {
        purchaseRequestHistoryRepository.deleteById(id);
    }

    private PurchaseRequestHistoryDTO mapToDTO(final PurchaseRequestHistory purchaseRequestHistory,
            final PurchaseRequestHistoryDTO purchaseRequestHistoryDTO) {
        purchaseRequestHistoryDTO.setId(purchaseRequestHistory.getId());
        purchaseRequestHistoryDTO.setStatus(purchaseRequestHistory.getStatus());
        purchaseRequestHistoryDTO.setComment(purchaseRequestHistory.getComment());
        purchaseRequestHistoryDTO.setPurchaseRequest(purchaseRequestHistory.getPurchaseRequest() == null ? null : purchaseRequestHistory.getPurchaseRequest().getId());
        return purchaseRequestHistoryDTO;
    }

    private PurchaseRequestHistory mapToEntity(
            final PurchaseRequestHistoryDTO purchaseRequestHistoryDTO,
            final PurchaseRequestHistory purchaseRequestHistory) {
        purchaseRequestHistory.setStatus(purchaseRequestHistoryDTO.getStatus());
        purchaseRequestHistory.setComment(purchaseRequestHistoryDTO.getComment());
        final PurchaseRequest purchaseRequest = purchaseRequestHistoryDTO.getPurchaseRequest() == null ? null : purchaseRequestRepository.findById(purchaseRequestHistoryDTO.getPurchaseRequest())
                .orElseThrow(() -> new NotFoundException("purchaseRequest not found"));
        purchaseRequestHistory.setPurchaseRequest(purchaseRequest);
        return purchaseRequestHistory;
    }

}
