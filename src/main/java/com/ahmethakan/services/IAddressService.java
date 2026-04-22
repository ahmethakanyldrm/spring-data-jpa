package com.ahmethakan.services;

import com.ahmethakan.dto.DtoAddress;

public interface IAddressService {
    public DtoAddress findAddressById(Long id);

}
