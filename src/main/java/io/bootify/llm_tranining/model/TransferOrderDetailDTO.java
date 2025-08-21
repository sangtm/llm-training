package io.bootify.llm_tranining.model;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class TransferOrderDetailDTO {

    private Integer id;

    private Integer quantity;

    @NotNull
    private Integer transferOrder;

    @NotNull
    private Integer productLot;

}
