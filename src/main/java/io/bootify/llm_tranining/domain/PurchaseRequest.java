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
public class PurchaseRequest {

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
    private String status;

    @Column(length = 256)
    private String description;

    @Column(nullable = false)
    private Integer projectId;

    @OneToMany(mappedBy = "purchaseRequest")
    private Set<Contract> purchaseRequestContracts = new HashSet<>();

    @OneToMany(mappedBy = "purchaseRequest")
    private Set<PrProduct> purchaseRequestPrProducts = new HashSet<>();

    @OneToMany(mappedBy = "purchaseRequest")
    private Set<PurchaseRequestHistory> purchaseRequestPurchaseRequestHistories = new HashSet<>();

}
