package com.ahmethakan.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DtoAddress {
    private Long id;

    private String description;

    private DtoCustomer customer;
}
