package io.bootify.llm_tranining.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class PurchaseRequestDTO {

    private Integer id;

    @Size(max = 64)
    private String status;

    @Size(max = 256)
    private String description;

    @NotNull
    private Integer projectId;

}
