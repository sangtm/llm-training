package io.bootify.llm_tranining.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class PurchaseRequestHistoryDTO {

    private Integer id;

    @Size(max = 45)
    private String status;

    @Size(max = 256)
    private String comment;

    @NotNull
    private Integer purchaseRequest;

}
