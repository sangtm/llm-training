package io.bootify.llm_tranining.service;

import io.bootify.llm_tranining.domain.PrProduct;
import io.bootify.llm_tranining.domain.Product;
import io.bootify.llm_tranining.domain.ProductLot;
import io.bootify.llm_tranining.domain.ProductUnit;
import io.bootify.llm_tranining.domain.ProjectedProduct;
import io.bootify.llm_tranining.model.ProductDTO;
import io.bootify.llm_tranining.repos.PrProductRepository;
import io.bootify.llm_tranining.repos.ProductLotRepository;
import io.bootify.llm_tranining.repos.ProductRepository;
import io.bootify.llm_tranining.repos.ProductUnitRepository;
import io.bootify.llm_tranining.repos.ProjectedProductRepository;
import io.bootify.llm_tranining.util.NotFoundException;
import io.bootify.llm_tranining.util.ReferencedWarning;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductUnitRepository productUnitRepository;
    private final ProductLotRepository productLotRepository;
    private final ProjectedProductRepository projectedProductRepository;
    private final PrProductRepository prProductRepository;

    public ProductService(final ProductRepository productRepository,
            final ProductUnitRepository productUnitRepository,
            final ProductLotRepository productLotRepository,
            final ProjectedProductRepository projectedProductRepository,
            final PrProductRepository prProductRepository) {
        this.productRepository = productRepository;
        this.productUnitRepository = productUnitRepository;
        this.productLotRepository = productLotRepository;
        this.projectedProductRepository = projectedProductRepository;
        this.prProductRepository = prProductRepository;
    }

    public List<ProductDTO> findAll() {
        final List<Product> products = productRepository.findAll(Sort.by("id"));
        return products.stream()
                .map(product -> mapToDTO(product, new ProductDTO()))
                .toList();
    }

    public ProductDTO get(final Integer id) {
        return productRepository.findById(id)
                .map(product -> mapToDTO(product, new ProductDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final ProductDTO productDTO) {
        final Product product = new Product();
        mapToEntity(productDTO, product);
        return productRepository.save(product).getId();
    }

    public void update(final Integer id, final ProductDTO productDTO) {
        final Product product = productRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(productDTO, product);
        productRepository.save(product);
    }

    public void delete(final Integer id) {
        productRepository.deleteById(id);
    }

    private ProductDTO mapToDTO(final Product product, final ProductDTO productDTO) {
        productDTO.setId(product.getId());
        productDTO.setProductCode(product.getProductCode());
        productDTO.setName(product.getName());
        productDTO.setDescription(product.getDescription());
        productDTO.setBrandName(product.getBrandName());
        productDTO.setOrigin(product.getOrigin());
        productDTO.setPictures(product.getPictures());
        productDTO.setProductUnit(product.getProductUnit() == null ? null : product.getProductUnit().getId());
        return productDTO;
    }

    private Product mapToEntity(final ProductDTO productDTO, final Product product) {
        product.setProductCode(productDTO.getProductCode());
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setBrandName(productDTO.getBrandName());
        product.setOrigin(productDTO.getOrigin());
        product.setPictures(productDTO.getPictures());
        final ProductUnit productUnit = productDTO.getProductUnit() == null ? null : productUnitRepository.findById(productDTO.getProductUnit())
                .orElseThrow(() -> new NotFoundException("productUnit not found"));
        product.setProductUnit(productUnit);
        return product;
    }

    public ReferencedWarning getReferencedWarning(final Integer id) {
        final ReferencedWarning referencedWarning = new ReferencedWarning();
        final Product product = productRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        final ProductLot productProductLot = productLotRepository.findFirstByProduct(product);
        if (productProductLot != null) {
            referencedWarning.setKey("product.productLot.product.referenced");
            referencedWarning.addParam(productProductLot.getId());
            return referencedWarning;
        }
        final ProjectedProduct productProjectedProduct = projectedProductRepository.findFirstByProduct(product);
        if (productProjectedProduct != null) {
            referencedWarning.setKey("product.projectedProduct.product.referenced");
            referencedWarning.addParam(productProjectedProduct.getId());
            return referencedWarning;
        }
        final PrProduct productPrProduct = prProductRepository.findFirstByProduct(product);
        if (productPrProduct != null) {
            referencedWarning.setKey("product.prProduct.product.referenced");
            referencedWarning.addParam(productPrProduct.getId());
            return referencedWarning;
        }
        return null;
    }

}
