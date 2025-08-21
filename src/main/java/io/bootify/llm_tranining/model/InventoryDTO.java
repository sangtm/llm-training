package io.bootify.llm_tranining.model;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class InventoryDTO {

    private Integer id;

    private Integer remainQuantity;

    @NotNull
    private Integer warehouse;

    @NotNull
    private Integer productLot;

}
