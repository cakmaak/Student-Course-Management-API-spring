package com.YusufZiya.Services.impl;

import java.beans.beancontext.BeanContext;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.YusufZiya.Repository.CustomerRepository;
import com.YusufZiya.Services.ICustomerService;
import com.YusufZiya.dto.DtoAdress;
import com.YusufZiya.dto.DtoCustomer;
import com.YusufZiya.entites.Adress;
import com.YusufZiya.entites.Customer;


@Service

public class CustomerServiceimpl implements ICustomerService{

	
	@Autowired
	private CustomerRepository customerRepository;
			
	@Override
	public DtoCustomer finDtoCustomerById(Long id) {
		DtoCustomer dtoCustomer=new DtoCustomer();
		DtoAdress dtoAdress=new DtoAdress();
		// TODO Auto-generated method stub
		Optional<Customer> optional=customerRepository.findById(id);
		if (optional.isEmpty()) {
			return null;
			
		}
		
		Customer customer=optional.get();
		
		Adress adress=optional.get().getAdress();
		
		BeanUtils.copyProperties(customer, dtoCustomer);
		BeanUtils.copyProperties(adress, dtoAdress);
		
		dtoCustomer.setAdress(dtoAdress);
		return dtoCustomer;
	}
	
	

	
	
		
}
	
	
		

