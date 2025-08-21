package io.bootify.llm_tranining.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter
public class Product {

    @Id
    @Column(nullable = false, updatable = false)
    @SequenceGenerator(
            name = "primary_sequence",
            sequenceName = "primary_sequence",
            allocationSize = 1,
            initialValue = 10000
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "primary_sequence"
    )
    private Integer id;

    @Column(length = 64)
    private String productCode;

    @Column(length = 128)
    private String name;

    @Column(length = 2048)
    private String description;

    @Column(length = 128)
    private String brandName;

    @Column(length = 45)
    private String origin;

    @Column(length = 2048)
    private String pictures;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_unit_id", nullable = false)
    private ProductUnit productUnit;

    @OneToMany(mappedBy = "product")
    private Set<ProductLot> productProductLots = new HashSet<>();

    @OneToMany(mappedBy = "product")
    private Set<ProjectedProduct> productProjectedProducts = new HashSet<>();

    @OneToMany(mappedBy = "product")
    private Set<PrProduct> productPrProducts = new HashSet<>();

}
