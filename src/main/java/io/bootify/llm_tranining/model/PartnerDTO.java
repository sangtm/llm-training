package io.bootify.llm_tranining.model;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class PartnerDTO {

    private Integer id;

    @Size(max = 256)
    private String name;

    @Size(max = 256)
    private String address;

    @Size(max = 45)
    private String phone;

    @Size(max = 45)
    private String taxCode;

    private Integer partnerType;

}
