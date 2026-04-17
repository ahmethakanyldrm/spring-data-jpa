package com.ahmethakan.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
// Insert Update işlemlerinde kullanılır
// çünkü dto ya katmadığımız katmak istemediğimiz datalar da olmalı
public class DtoStudentIU {
    private String firstName;
    private String lastName;
    private Date birthOfDate;
}
