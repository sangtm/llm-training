package io.bootify.llm_tranining.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter
public class Partner {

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

    @Column(length = 256)
    private String name;

    @Column(length = 256)
    private String address;

    @Column(length = 45)
    private String phone;

    @Column(length = 45)
    private String taxCode;

    @Column
    private Integer partnerType;

    @OneToMany(mappedBy = "partner")
    private Set<Contract> partnerContracts = new HashSet<>();

    @OneToMany(mappedBy = "partner")
    private Set<ProjectedProduct> partnerProjectedProducts = new HashSet<>();

    @OneToMany(mappedBy = "partner")
    private Set<PrProduct> partnerPrProducts = new HashSet<>();

}
