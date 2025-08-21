package io.bootify.llm_tranining.model;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ProjectedProductDTO {

    private Integer id;

    private Double buyingPrice;

    private Double sellingPrice;

    private Double profit;

    private Double feeBank;

    private Double feeTax;

    private Double feeTransport;

    private Double feeExtra;

    private Integer quantity;

    @NotNull
    private Integer projectId;

    @NotNull
    private Integer product;

    @NotNull
    private Integer partner;

}
