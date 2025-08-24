package com.YusufZiya.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.YusufZiya.Services.IAddressService;
import com.YusufZiya.controller.IAddress;
import com.YusufZiya.dto.DtoAdress;

@RestController
@RequestMapping("/rest/api/address")
public class AddressControllerimpl implements IAddress {
	
	@Autowired
	private IAddressService addressService;
	
	
	@GetMapping(path = "/list/{id}")
	@Override
	public DtoAdress findAddressById(@PathVariable(name = "id")Long id) {
		// TODO Auto-generated method stub
		return addressService.findAddressById(id) ;
	}

}
