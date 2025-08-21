package io.bootify.llm_tranining.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ProductDTO {

    private Integer id;

    @Size(max = 64)
    private String productCode;

    @Size(max = 128)
    private String name;

    @Size(max = 2048)
    private String description;

    @Size(max = 128)
    private String brandName;

    @Size(max = 45)
    private String origin;

    @Size(max = 2048)
    private String pictures;

    @NotNull
    private Integer productUnit;

}
