package io.bootify.llm_tranining.model;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ProductUnitDTO {

    private Integer id;

    @Size(max = 64)
    private String name;

    @Size(max = 256)
    private String description;

}
