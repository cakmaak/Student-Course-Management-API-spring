package com.YusufZiya.Services.impl;

import java.util.Optional;

import org.apache.catalina.mbeans.MBeanUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.YusufZiya.Repository.AddressRepository;
import com.YusufZiya.Services.IAddressService;
import com.YusufZiya.controller.IAddress;
import com.YusufZiya.dto.DtoAdress;
import com.YusufZiya.dto.DtoCustomer;
import com.YusufZiya.entites.Adress;
import com.YusufZiya.entites.Customer;


@Service
public class Addressimpl implements IAddressService{
	
	@Autowired
	private AddressRepository adressRepository;
	
	
	
	@Override
	public DtoAdress findAddressById(Long id) {
		
		DtoAdress dtoAdress=new DtoAdress();
		
		Optional<Adress> optional= adressRepository.findById(id);
		if (optional.isEmpty()){
			
			
			return null;
			
			
		}
		Adress adress=optional.get();
		BeanUtils.copyProperties(adress, dtoAdress);
		dtoAdress.setCustomer(new DtoCustomer());
		
		DtoCustomer dtoCustomer=new DtoCustomer();
		dtoCustomer.setId(adress.getCustomer().getId());
		dtoCustomer.setName(adress.getCustomer().getName());
		//dtoCustomer.setAdress(dtoAdress);
		
		dtoAdress.setCustomer(dtoCustomer);
		
		return dtoAdress;
		
		
		
		
		
	}
	
	
	
	
	

}
