package io.bootify.llm_tranining.model;

import jakarta.validation.constraints.NotNull;
import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class PrProductDTO {

    private Integer id;

    private Double price;

    private Integer quantity;

    private OffsetDateTime estimatedReceiveDate;

    @NotNull
    private Integer product;

    @NotNull
    private Integer purchaseRequest;

    @NotNull
    private Integer partner;

}
