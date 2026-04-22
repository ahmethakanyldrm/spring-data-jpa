package com.ahmethakan.controller;


import com.ahmethakan.dto.DtoCustomer;

public interface ICustomerController {

    public DtoCustomer findCustomerById(Long id);
}
