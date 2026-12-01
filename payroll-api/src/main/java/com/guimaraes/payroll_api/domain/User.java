package com.guimaraes.payroll_api.domain;

import lombok.*;

import static lombok.EqualsAndHashCode.Include;

@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class User {

    private Long id;
    private String name;
    private String email;
    private String password;
    private Double hourlyPrice;

}
