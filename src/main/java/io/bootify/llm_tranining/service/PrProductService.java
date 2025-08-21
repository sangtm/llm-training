package io.bootify.llm_tranining.service;

import io.bootify.llm_tranining.domain.Partner;
import io.bootify.llm_tranining.domain.PrProduct;
import io.bootify.llm_tranining.domain.Product;
import io.bootify.llm_tranining.domain.PurchaseRequest;
import io.bootify.llm_tranining.model.PrProductDTO;
import io.bootify.llm_tranining.repos.PartnerRepository;
import io.bootify.llm_tranining.repos.PrProductRepository;
import io.bootify.llm_tranining.repos.ProductRepository;
import io.bootify.llm_tranining.repos.PurchaseRequestRepository;
import io.bootify.llm_tranining.util.NotFoundException;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class PrProductService {

    private final PrProductRepository prProductRepository;
    private final ProductRepository productRepository;
    private final PurchaseRequestRepository purchaseRequestRepository;
    private final PartnerRepository partnerRepository;

    public PrProductService(final PrProductRepository prProductRepository,
            final ProductRepository productRepository,
            final PurchaseRequestRepository purchaseRequestRepository,
            final PartnerRepository partnerRepository) {
        this.prProductRepository = prProductRepository;
        this.productRepository = productRepository;
        this.purchaseRequestRepository = purchaseRequestRepository;
        this.partnerRepository = partnerRepository;
    }

    public List<PrProductDTO> findAll() {
        final List<PrProduct> prProducts = prProductRepository.findAll(Sort.by("id"));
        return prProducts.stream()
                .map(prProduct -> mapToDTO(prProduct, new PrProductDTO()))
                .toList();
    }

    public PrProductDTO get(final Integer id) {
        return prProductRepository.findById(id)
                .map(prProduct -> mapToDTO(prProduct, new PrProductDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final PrProductDTO prProductDTO) {
        final PrProduct prProduct = new PrProduct();
        mapToEntity(prProductDTO, prProduct);
        return prProductRepository.save(prProduct).getId();
    }

    public void update(final Integer id, final PrProductDTO prProductDTO) {
        final PrProduct prProduct = prProductRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(prProductDTO, prProduct);
        prProductRepository.save(prProduct);
    }

    public void delete(final Integer id) {
        prProductRepository.deleteById(id);
    }

    private PrProductDTO mapToDTO(final PrProduct prProduct, final PrProductDTO prProductDTO) {
        prProductDTO.setId(prProduct.getId());
        prProductDTO.setPrice(prProduct.getPrice());
        prProductDTO.setQuantity(prProduct.getQuantity());
        prProductDTO.setEstimatedReceiveDate(prProduct.getEstimatedReceiveDate());
        prProductDTO.setProduct(prProduct.getProduct() == null ? null : prProduct.getProduct().getId());
        prProductDTO.setPurchaseRequest(prProduct.getPurchaseRequest() == null ? null : prProduct.getPurchaseRequest().getId());
        prProductDTO.setPartner(prProduct.getPartner() == null ? null : prProduct.getPartner().getId());
        return prProductDTO;
    }

    private PrProduct mapToEntity(final PrProductDTO prProductDTO, final PrProduct prProduct) {
        prProduct.setPrice(prProductDTO.getPrice());
        prProduct.setQuantity(prProductDTO.getQuantity());
        prProduct.setEstimatedReceiveDate(prProductDTO.getEstimatedReceiveDate());
        final Product product = prProductDTO.getProduct() == null ? null : productRepository.findById(prProductDTO.getProduct())
                .orElseThrow(() -> new NotFoundException("product not found"));
        prProduct.setProduct(product);
        final PurchaseRequest purchaseRequest = prProductDTO.getPurchaseRequest() == null ? null : purchaseRequestRepository.findById(prProductDTO.getPurchaseRequest())
                .orElseThrow(() -> new NotFoundException("purchaseRequest not found"));
        prProduct.setPurchaseRequest(purchaseRequest);
        final Partner partner = prProductDTO.getPartner() == null ? null : partnerRepository.findById(prProductDTO.getPartner())
                .orElseThrow(() -> new NotFoundException("partner not found"));
        prProduct.setPartner(partner);
        return prProduct;
    }

}
