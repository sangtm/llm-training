package io.bootify.llm_tranining.repos;

import io.bootify.llm_tranining.domain.Partner;
import io.bootify.llm_tranining.domain.Product;
import io.bootify.llm_tranining.domain.ProjectedProduct;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProjectedProductRepository extends JpaRepository<ProjectedProduct, Integer> {

    ProjectedProduct findFirstByProduct(Product product);

    ProjectedProduct findFirstByPartner(Partner partner);

}
