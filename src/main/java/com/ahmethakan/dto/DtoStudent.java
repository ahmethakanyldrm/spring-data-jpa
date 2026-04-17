package com.ahmethakan.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
// Get isteklerinde kullanılır
public class DtoStudent {
    private String firstName;
    private String lastName;
}
