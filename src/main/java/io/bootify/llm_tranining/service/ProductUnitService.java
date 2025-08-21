package io.bootify.llm_tranining.service;

import io.bootify.llm_tranining.domain.Product;
import io.bootify.llm_tranining.domain.ProductUnit;
import io.bootify.llm_tranining.model.ProductUnitDTO;
import io.bootify.llm_tranining.repos.ProductRepository;
import io.bootify.llm_tranining.repos.ProductUnitRepository;
import io.bootify.llm_tranining.util.NotFoundException;
import io.bootify.llm_tranining.util.ReferencedWarning;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class ProductUnitService {

    private final ProductUnitRepository productUnitRepository;
    private final ProductRepository productRepository;

    public ProductUnitService(final ProductUnitRepository productUnitRepository,
            final ProductRepository productRepository) {
        this.productUnitRepository = productUnitRepository;
        this.productRepository = productRepository;
    }

    public List<ProductUnitDTO> findAll() {
        final List<ProductUnit> productUnits = productUnitRepository.findAll(Sort.by("id"));
        return productUnits.stream()
                .map(productUnit -> mapToDTO(productUnit, new ProductUnitDTO()))
                .toList();
    }

    public ProductUnitDTO get(final Integer id) {
        return productUnitRepository.findById(id)
                .map(productUnit -> mapToDTO(productUnit, new ProductUnitDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Integer create(final ProductUnitDTO productUnitDTO) {
        final ProductUnit productUnit = new ProductUnit();
        mapToEntity(productUnitDTO, productUnit);
        return productUnitRepository.save(productUnit).getId();
    }

    public void update(final Integer id, final ProductUnitDTO productUnitDTO) {
        final ProductUnit productUnit = productUnitRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(productUnitDTO, productUnit);
        productUnitRepository.save(productUnit);
    }

    public void delete(final Integer id) {
        productUnitRepository.deleteById(id);
    }

    private ProductUnitDTO mapToDTO(final ProductUnit productUnit,
            final ProductUnitDTO productUnitDTO) {
        productUnitDTO.setId(productUnit.getId());
        productUnitDTO.setName(productUnit.getName());
        productUnitDTO.setDescription(productUnit.getDescription());
        return productUnitDTO;
    }

    private ProductUnit mapToEntity(final ProductUnitDTO productUnitDTO,
            final ProductUnit productUnit) {
        productUnit.setName(productUnitDTO.getName());
        productUnit.setDescription(productUnitDTO.getDescription());
        return productUnit;
    }

    public ReferencedWarning getReferencedWarning(final Integer id) {
        final ReferencedWarning referencedWarning = new ReferencedWarning();
        final ProductUnit productUnit = productUnitRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        final Product productUnitProduct = productRepository.findFirstByProductUnit(productUnit);
        if (productUnitProduct != null) {
            referencedWarning.setKey("productUnit.product.productUnit.referenced");
            referencedWarning.addParam(productUnitProduct.getId());
            return referencedWarning;
        }
        return null;
    }

}
