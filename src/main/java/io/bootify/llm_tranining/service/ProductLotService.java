package io.bootify.llm_tranining.service;

import io.bootify.llm_tranining.domain.Contract;
import io.bootify.llm_tranining.domain.ContractProduct;
import io.bootify.llm_tranining.domain.Inventory;
import io.bootify.llm_tranining.domain.InventoryTransaction;
import io.bootify.llm_tranining.domain.Product;
import io.bootify.llm_tranining.domain.ProductLot;
import io.bootify.llm_tranining.domain.TransferOrderDetail;
import io.bootify.llm_tranining.model.ProductLotDTO;
import io.bootify.llm_tranining.repos.ContractProductRepository;
import io.bootify.llm_tranining.repos.ContractRepository;
import io.bootify.llm_tranining.repos.InventoryRepository;
import io.bootify.llm_tranining.repos.InventoryTransactionRepository;
import io.bootify.llm_tranining.repos.ProductLotRepository;
import io.bootify.llm_tranining.repos.ProductRepository;
import io.bootify.llm_tranining.repos.TransferOrderDetailRepository;
import io.bootify.llm_tranining.util.NotFoundException;
import io.bootify.llm_tranining.util.ReferencedWarning;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class ProductLotService {

    private final ProductLotRepository productLotRepository;
    private final ProductRepository productRepository;
    private final ContractRepository contractRepository;
    private final ContractProductRepository contractProductRepository;
    private final InventoryRepository inventoryRepository;
    private final InventoryTransactionRepository inventoryTransactionRepository;
    private final TransferOrderDetailRepository transferOrderDetailRepository;

    public ProductLotService(final ProductLotRepository productLotRepository,
            final ProductRepository productRepository, final ContractRepository contractRepository,
            final ContractProductRepository contractProductRepository,
            final InventoryRepository inventoryRepository,
            final InventoryTransactionRepository inventoryTransactionRepository,
            final TransferOrderDetailRepository transferOrderDetailRepository) {
        this.productLotRepository = productLotRepository;
        this.productRepository = productRepository;
        this.contractRepository = contractRepository;
        this.contractProductRepository = contractProductRepository;
        this.inventoryRepository = inventoryRepository;
        this.inventoryTransactionRepository = inventoryTransactionRepository;
        this.transferOrderDetailRepository = transferOrderDetailRepository;
    }

    public List<ProductLotDTO> findAll() {
        final List<ProductLot> productLots = productLotRepository.findAll(Sort.by("id"));
        return productLots.stream()
                .map(productLot -> mapToDTO(productLot, new ProductLotDTO()))
                .toList();
    }

    public ProductLotDTO get(final Integer id) {
        return productLotRepository.findById(id)
                .map(productLot -> mapToDTO(productLot, new ProductLotDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final ProductLotDTO productLotDTO) {
        final ProductLot productLot = new ProductLot();
        mapToEntity(productLotDTO, productLot);
        return productLotRepository.save(productLot).getId();
    }

    public void update(final Integer id, final ProductLotDTO productLotDTO) {
        final ProductLot productLot = productLotRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(productLotDTO, productLot);
        productLotRepository.save(productLot);
    }

    public void delete(final Integer id) {
        productLotRepository.deleteById(id);
    }

    private ProductLotDTO mapToDTO(final ProductLot productLot, final ProductLotDTO productLotDTO) {
        productLotDTO.setId(productLot.getId());
        productLotDTO.setPurchasePrice(productLot.getPurchasePrice());
        productLotDTO.setQuantity(productLot.getQuantity());
        productLotDTO.setReceivedDate(productLot.getReceivedDate());
        productLotDTO.setProduct(productLot.getProduct() == null ? null : productLot.getProduct().getId());
        productLotDTO.setBuyingContract(productLot.getBuyingContract() == null ? null : productLot.getBuyingContract().getId());
        return productLotDTO;
    }

    private ProductLot mapToEntity(final ProductLotDTO productLotDTO, final ProductLot productLot) {
        productLot.setPurchasePrice(productLotDTO.getPurchasePrice());
        productLot.setQuantity(productLotDTO.getQuantity());
        productLot.setReceivedDate(productLotDTO.getReceivedDate());
        final Product product = productLotDTO.getProduct() == null ? null : productRepository.findById(productLotDTO.getProduct())
                .orElseThrow(() -> new NotFoundException("product not found"));
        productLot.setProduct(product);
        final Contract buyingContract = productLotDTO.getBuyingContract() == null ? null : contractRepository.findById(productLotDTO.getBuyingContract())
                .orElseThrow(() -> new NotFoundException("buyingContract not found"));
        productLot.setBuyingContract(buyingContract);
        return productLot;
    }

    public ReferencedWarning getReferencedWarning(final Integer id) {
        final ReferencedWarning referencedWarning = new ReferencedWarning();
        final ProductLot productLot = productLotRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        final ContractProduct productLotContractProduct = contractProductRepository.findFirstByProductLot(productLot);
        if (productLotContractProduct != null) {
            referencedWarning.setKey("productLot.contractProduct.productLot.referenced");
            referencedWarning.addParam(productLotContractProduct.getId());
            return referencedWarning;
        }
        final Inventory productLotInventory = inventoryRepository.findFirstByProductLot(productLot);
        if (productLotInventory != null) {
            referencedWarning.setKey("productLot.inventory.productLot.referenced");
            referencedWarning.addParam(productLotInventory.getId());
            return referencedWarning;
        }
        final InventoryTransaction productLotInventoryTransaction = inventoryTransactionRepository.findFirstByProductLot(productLot);
        if (productLotInventoryTransaction != null) {
            referencedWarning.setKey("productLot.inventoryTransaction.productLot.referenced");
            referencedWarning.addParam(productLotInventoryTransaction.getId());
            return referencedWarning;
        }
        final TransferOrderDetail productLotTransferOrderDetail = transferOrderDetailRepository.findFirstByProductLot(productLot);
        if (productLotTransferOrderDetail != null) {
            referencedWarning.setKey("productLot.transferOrderDetail.productLot.referenced");
            referencedWarning.addParam(productLotTransferOrderDetail.getId());
            return referencedWarning;
        }
        return null;
    }

}
