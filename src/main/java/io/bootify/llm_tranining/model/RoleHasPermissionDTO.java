package io.bootify.llm_tranining.model;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class RoleHasPermissionDTO {

    private Integer id;

    @NotNull
    private Integer role;

    @NotNull
    private Integer permission;

}
