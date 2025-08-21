package io.bootify.llm_tranining.service;

import io.bootify.llm_tranining.domain.Partner;
import io.bootify.llm_tranining.domain.Product;
import io.bootify.llm_tranining.domain.ProjectedProduct;
import io.bootify.llm_tranining.model.ProjectedProductDTO;
import io.bootify.llm_tranining.repos.PartnerRepository;
import io.bootify.llm_tranining.repos.ProductRepository;
import io.bootify.llm_tranining.repos.ProjectedProductRepository;
import io.bootify.llm_tranining.util.NotFoundException;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class ProjectedProductService {

    private final ProjectedProductRepository projectedProductRepository;
    private final ProductRepository productRepository;
    private final PartnerRepository partnerRepository;

    public ProjectedProductService(final ProjectedProductRepository projectedProductRepository,
            final ProductRepository productRepository, final PartnerRepository partnerRepository) {
        this.projectedProductRepository = projectedProductRepository;
        this.productRepository = productRepository;
        this.partnerRepository = partnerRepository;
    }

    public List<ProjectedProductDTO> findAll() {
        final List<ProjectedProduct> projectedProducts = projectedProductRepository.findAll(Sort.by("id"));
        return projectedProducts.stream()
                .map(projectedProduct -> mapToDTO(projectedProduct, new ProjectedProductDTO()))
                .toList();
    }

    public ProjectedProductDTO get(final Integer id) {
        return projectedProductRepository.findById(id)
                .map(projectedProduct -> mapToDTO(projectedProduct, new ProjectedProductDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final ProjectedProductDTO projectedProductDTO) {
        final ProjectedProduct projectedProduct = new ProjectedProduct();
        mapToEntity(projectedProductDTO, projectedProduct);
        return projectedProductRepository.save(projectedProduct).getId();
    }

    public void update(final Integer id, final ProjectedProductDTO projectedProductDTO) {
        final ProjectedProduct projectedProduct = projectedProductRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(projectedProductDTO, projectedProduct);
        projectedProductRepository.save(projectedProduct);
    }

    public void delete(final Integer id) {
        projectedProductRepository.deleteById(id);
    }

    private ProjectedProductDTO mapToDTO(final ProjectedProduct projectedProduct,
            final ProjectedProductDTO projectedProductDTO) {
        projectedProductDTO.setId(projectedProduct.getId());
        projectedProductDTO.setBuyingPrice(projectedProduct.getBuyingPrice());
        projectedProductDTO.setSellingPrice(projectedProduct.getSellingPrice());
        projectedProductDTO.setProfit(projectedProduct.getProfit());
        projectedProductDTO.setFeeBank(projectedProduct.getFeeBank());
        projectedProductDTO.setFeeTax(projectedProduct.getFeeTax());
        projectedProductDTO.setFeeTransport(projectedProduct.getFeeTransport());
        projectedProductDTO.setFeeExtra(projectedProduct.getFeeExtra());
        projectedProductDTO.setQuantity(projectedProduct.getQuantity());
        projectedProductDTO.setProjectId(projectedProduct.getProjectId());
        projectedProductDTO.setProduct(projectedProduct.getProduct() == null ? null : projectedProduct.getProduct().getId());
        projectedProductDTO.setPartner(projectedProduct.getPartner() == null ? null : projectedProduct.getPartner().getId());
        return projectedProductDTO;
    }

    private ProjectedProduct mapToEntity(final ProjectedProductDTO projectedProductDTO,
            final ProjectedProduct projectedProduct) {
        projectedProduct.setBuyingPrice(projectedProductDTO.getBuyingPrice());
        projectedProduct.setSellingPrice(projectedProductDTO.getSellingPrice());
        projectedProduct.setProfit(projectedProductDTO.getProfit());
        projectedProduct.setFeeBank(projectedProductDTO.getFeeBank());
        projectedProduct.setFeeTax(projectedProductDTO.getFeeTax());
        projectedProduct.setFeeTransport(projectedProductDTO.getFeeTransport());
        projectedProduct.setFeeExtra(projectedProductDTO.getFeeExtra());
        projectedProduct.setQuantity(projectedProductDTO.getQuantity());
        projectedProduct.setProjectId(projectedProductDTO.getProjectId());
        final Product product = projectedProductDTO.getProduct() == null ? null : productRepository.findById(projectedProductDTO.getProduct())
                .orElseThrow(() -> new NotFoundException("product not found"));
        projectedProduct.setProduct(product);
        final Partner partner = projectedProductDTO.getPartner() == null ? null : partnerRepository.findById(projectedProductDTO.getPartner())
                .orElseThrow(() -> new NotFoundException("partner not found"));
        projectedProduct.setPartner(partner);
        return projectedProduct;
    }

}
