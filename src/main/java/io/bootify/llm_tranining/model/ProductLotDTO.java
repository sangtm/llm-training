package io.bootify.llm_tranining.model;

import jakarta.validation.constraints.NotNull;
import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ProductLotDTO {

    private Integer id;

    private Double purchasePrice;

    private Integer quantity;

    private OffsetDateTime receivedDate;

    @NotNull
    private Integer product;

    @NotNull
    private Integer buyingContract;

}
