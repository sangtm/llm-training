package io.bootify.llm_tranining.model;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class PermissionDTO {

    private Integer id;

    @Size(max = 45)
    private String name;

    @Size(max = 128)
    private String description;

}
