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
public class Warehouse {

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

    @Column(length = 45)
    private String name;

    @Column(length = 1024)
    private String description;

    @OneToMany(mappedBy = "warehouse")
    private Set<Inventory> warehouseInventories = new HashSet<>();

    @OneToMany(mappedBy = "warehouse")
    private Set<InventoryTransaction> warehouseInventoryTransactions = new HashSet<>();

    @OneToMany(mappedBy = "fromWarehouse")
    private Set<TransferOrder> fromWarehouseTransferOrders = new HashSet<>();

    @OneToMany(mappedBy = "toWarehouse")
    private Set<TransferOrder> toWarehouseTransferOrders = new HashSet<>();

}
