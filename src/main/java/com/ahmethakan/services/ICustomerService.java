package com.ahmethakan.services;

import com.ahmethakan.dto.DtoCustomer;

public interface ICustomerService {

    public DtoCustomer findCustomerById(Long id);
}
