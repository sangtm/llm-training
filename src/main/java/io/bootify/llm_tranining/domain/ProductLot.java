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
import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter
public class ProductLot {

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
    private Double purchasePrice;

    @Column
    private Integer quantity;

    @Column
    private OffsetDateTime receivedDate;

    @OneToMany(mappedBy = "productLot")
    private Set<ContractProduct> productLotContractProducts = new HashSet<>();

    @OneToMany(mappedBy = "productLot")
    private Set<Inventory> productLotInventories = new HashSet<>();

    @OneToMany(mappedBy = "productLot")
    private Set<InventoryTransaction> productLotInventoryTransactions = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "buying_contract_id", nullable = false)
    private Contract buyingContract;

    @OneToMany(mappedBy = "productLot")
    private Set<TransferOrderDetail> productLotTransferOrderDetails = new HashSet<>();

}
