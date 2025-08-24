package com.YusufZiya.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.YusufZiya.Services.ICustomerService;
import com.YusufZiya.Services.impl.CustomerServiceimpl;
import com.YusufZiya.controller.ICustomerController;
import com.YusufZiya.dto.DtoCustomer;


@RestController
@RequestMapping(path ="/rest/api/customer" )
public class CustomerControllerimpl implements ICustomerController{
	
	@Autowired
	private ICustomerService customerService;
	
	@GetMapping(path = "list/{id}")
	@Override
	public DtoCustomer finDtoCustomerById(@PathVariable(name = "id") Long id) {
		
		return customerService.finDtoCustomerById(id);
	}
	
	
}
