package io.bootify.llm_tranining.service;

import io.bootify.llm_tranining.domain.ProductLot;
import io.bootify.llm_tranining.domain.TransferOrder;
import io.bootify.llm_tranining.domain.TransferOrderDetail;
import io.bootify.llm_tranining.model.TransferOrderDetailDTO;
import io.bootify.llm_tranining.repos.ProductLotRepository;
import io.bootify.llm_tranining.repos.TransferOrderDetailRepository;
import io.bootify.llm_tranining.repos.TransferOrderRepository;
import io.bootify.llm_tranining.util.NotFoundException;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class TransferOrderDetailService {

    private final TransferOrderDetailRepository transferOrderDetailRepository;
    private final TransferOrderRepository transferOrderRepository;
    private final ProductLotRepository productLotRepository;

    public TransferOrderDetailService(
            final TransferOrderDetailRepository transferOrderDetailRepository,
            final TransferOrderRepository transferOrderRepository,
            final ProductLotRepository productLotRepository) {
        this.transferOrderDetailRepository = transferOrderDetailRepository;
        this.transferOrderRepository = transferOrderRepository;
        this.productLotRepository = productLotRepository;
    }

    public List<TransferOrderDetailDTO> findAll() {
        final List<TransferOrderDetail> transferOrderDetails = transferOrderDetailRepository.findAll(Sort.by("id"));
        return transferOrderDetails.stream()
                .map(transferOrderDetail -> mapToDTO(transferOrderDetail, new TransferOrderDetailDTO()))
                .toList();
    }

    public TransferOrderDetailDTO get(final Integer id) {
        return transferOrderDetailRepository.findById(id)
                .map(transferOrderDetail -> mapToDTO(transferOrderDetail, new TransferOrderDetailDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final TransferOrderDetailDTO transferOrderDetailDTO) {
        final TransferOrderDetail transferOrderDetail = new TransferOrderDetail();
        mapToEntity(transferOrderDetailDTO, transferOrderDetail);
        return transferOrderDetailRepository.save(transferOrderDetail).getId();
    }

    public void update(final Integer id, final TransferOrderDetailDTO transferOrderDetailDTO) {
        final TransferOrderDetail transferOrderDetail = transferOrderDetailRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(transferOrderDetailDTO, transferOrderDetail);
        transferOrderDetailRepository.save(transferOrderDetail);
    }

    public void delete(final Integer id) {
        transferOrderDetailRepository.deleteById(id);
    }

    private TransferOrderDetailDTO mapToDTO(final TransferOrderDetail transferOrderDetail,
            final TransferOrderDetailDTO transferOrderDetailDTO) {
        transferOrderDetailDTO.setId(transferOrderDetail.getId());
        transferOrderDetailDTO.setQuantity(transferOrderDetail.getQuantity());
        transferOrderDetailDTO.setTransferOrder(transferOrderDetail.getTransferOrder() == null ? null : transferOrderDetail.getTransferOrder().getId());
        transferOrderDetailDTO.setProductLot(transferOrderDetail.getProductLot() == null ? null : transferOrderDetail.getProductLot().getId());
        return transferOrderDetailDTO;
    }

    private TransferOrderDetail mapToEntity(final TransferOrderDetailDTO transferOrderDetailDTO,
            final TransferOrderDetail transferOrderDetail) {
        transferOrderDetail.setQuantity(transferOrderDetailDTO.getQuantity());
        final TransferOrder transferOrder = transferOrderDetailDTO.getTransferOrder() == null ? null : transferOrderRepository.findById(transferOrderDetailDTO.getTransferOrder())
                .orElseThrow(() -> new NotFoundException("transferOrder not found"));
        transferOrderDetail.setTransferOrder(transferOrder);
        final ProductLot productLot = transferOrderDetailDTO.getProductLot() == null ? null : productLotRepository.findById(transferOrderDetailDTO.getProductLot())
                .orElseThrow(() -> new NotFoundException("productLot not found"));
        transferOrderDetail.setProductLot(productLot);
        return transferOrderDetail;
    }

}
