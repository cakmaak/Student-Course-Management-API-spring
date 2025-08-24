package com.YusufZiya.Services;

import com.YusufZiya.dto.DtoCustomer;

import jakarta.persistence.Column;

public interface ICustomerService {
	public DtoCustomer finDtoCustomerById(Long id);
	

}
