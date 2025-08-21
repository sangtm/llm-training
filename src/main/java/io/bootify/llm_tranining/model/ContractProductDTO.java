package io.bootify.llm_tranining.model;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ContractProductDTO {

    private Integer id;

    private Double sellPrice;

    private Integer quantity;

    private Double totalPrice;

    private Integer status;

    @NotNull
    private Integer contract;

    @NotNull
    private Integer productLot;

}
