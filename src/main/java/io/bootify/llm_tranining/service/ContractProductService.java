package io.bootify.llm_tranining.service;

import io.bootify.llm_tranining.domain.Contract;
import io.bootify.llm_tranining.domain.ContractProduct;
import io.bootify.llm_tranining.domain.ProductLot;
import io.bootify.llm_tranining.model.ContractProductDTO;
import io.bootify.llm_tranining.repos.ContractProductRepository;
import io.bootify.llm_tranining.repos.ContractRepository;
import io.bootify.llm_tranining.repos.ProductLotRepository;
import io.bootify.llm_tranining.util.NotFoundException;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class ContractProductService {

    private final ContractProductRepository contractProductRepository;
    private final ContractRepository contractRepository;
    private final ProductLotRepository productLotRepository;

    public ContractProductService(final ContractProductRepository contractProductRepository,
            final ContractRepository contractRepository,
            final ProductLotRepository productLotRepository) {
        this.contractProductRepository = contractProductRepository;
        this.contractRepository = contractRepository;
        this.productLotRepository = productLotRepository;
    }

    public List<ContractProductDTO> findAll() {
        final List<ContractProduct> contractProducts = contractProductRepository.findAll(Sort.by("id"));
        return contractProducts.stream()
                .map(contractProduct -> mapToDTO(contractProduct, new ContractProductDTO()))
                .toList();
    }

    public ContractProductDTO get(final Integer id) {
        return contractProductRepository.findById(id)
                .map(contractProduct -> mapToDTO(contractProduct, new ContractProductDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final ContractProductDTO contractProductDTO) {
        final ContractProduct contractProduct = new ContractProduct();
        mapToEntity(contractProductDTO, contractProduct);
        return contractProductRepository.save(contractProduct).getId();
    }

    public void update(final Integer id, final ContractProductDTO contractProductDTO) {
        final ContractProduct contractProduct = contractProductRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(contractProductDTO, contractProduct);
        contractProductRepository.save(contractProduct);
    }

    public void delete(final Integer id) {
        contractProductRepository.deleteById(id);
    }

    private ContractProductDTO mapToDTO(final ContractProduct contractProduct,
            final ContractProductDTO contractProductDTO) {
        contractProductDTO.setId(contractProduct.getId());
        contractProductDTO.setSellPrice(contractProduct.getSellPrice());
        contractProductDTO.setQuantity(contractProduct.getQuantity());
        contractProductDTO.setTotalPrice(contractProduct.getTotalPrice());
        contractProductDTO.setStatus(contractProduct.getStatus());
        contractProductDTO.setContract(contractProduct.getContract() == null ? null : contractProduct.getContract().getId());
        contractProductDTO.setProductLot(contractProduct.getProductLot() == null ? null : contractProduct.getProductLot().getId());
        return contractProductDTO;
    }

    private ContractProduct mapToEntity(final ContractProductDTO contractProductDTO,
            final ContractProduct contractProduct) {
        contractProduct.setSellPrice(contractProductDTO.getSellPrice());
        contractProduct.setQuantity(contractProductDTO.getQuantity());
        contractProduct.setTotalPrice(contractProductDTO.getTotalPrice());
        contractProduct.setStatus(contractProductDTO.getStatus());
        final Contract contract = contractProductDTO.getContract() == null ? null : contractRepository.findById(contractProductDTO.getContract())
                .orElseThrow(() -> new NotFoundException("contract not found"));
        contractProduct.setContract(contract);
        final ProductLot productLot = contractProductDTO.getProductLot() == null ? null : productLotRepository.findById(contractProductDTO.getProductLot())
                .orElseThrow(() -> new NotFoundException("productLot not found"));
        contractProduct.setProductLot(productLot);
        return contractProduct;
    }

}
