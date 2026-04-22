package com.ahmethakan.controller;

import com.ahmethakan.dto.DtoAddress;

public interface IAddressController {
    public DtoAddress findAddressById(Long id);
}
