package io.bootify.llm_tranining.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class UserDTO {

    private Integer id;

    @Size(max = 128)
    private String fullName;

    @Size(max = 45)
    private String phone;

    @Size(max = 256)
    private String address;

    @Size(max = 128)
    private String username;

    @Size(max = 128)
    private String password;

    @Size(max = 256)
    private String description;

    private Integer isActive;

    @Size(max = 45)
    private String title;

    @Size(max = 45)
    private String position;

    @NotNull
    private Integer team;

    @NotNull
    private Integer role;

}
