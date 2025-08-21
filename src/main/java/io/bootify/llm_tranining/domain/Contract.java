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
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter
public class Contract {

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

    @Column
    private OffsetDateTime date;

    @Column(precision = 12, scale = 2)
    private BigDecimal totalAmount;

    @Column
    private String status;

    @Column
    private Integer contractType;

    @Column(nullable = false)
    private Integer projectId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "partner_id", nullable = false)
    private Partner partner;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "purchase_request_id", nullable = false)
    private PurchaseRequest purchaseRequest;

    @OneToMany(mappedBy = "contract")
    private Set<ContractProduct> contractContractProducts = new HashSet<>();

    @OneToMany(mappedBy = "contract")
    private Set<Invoice> contractInvoices = new HashSet<>();

    @OneToMany(mappedBy = "contract")
    private Set<Payment> contractPayments = new HashSet<>();

    @OneToMany(mappedBy = "buyingContract")
    private Set<ProductLot> buyingContractProductLots = new HashSet<>();

}
