package com.eshop.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Customer {

    private Integer id;
    private String name;
    private String mobile;
    private String gender;
    private String address;

}
