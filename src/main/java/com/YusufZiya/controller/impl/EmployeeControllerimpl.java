package com.YusufZiya.controller.impl;

import java.util.List;
import java.util.jar.Attributes.Name;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.YusufZiya.Services.IEmployeeServices;
import com.YusufZiya.controller.IEmployeeController;
import com.YusufZiya.dto.DtoCustomer;
import com.YusufZiya.dto.DtoEmployee;

@RestController
@RequestMapping( "/rest/api/employee")
public class EmployeeControllerimpl implements IEmployeeController{
	
	@Autowired
	private IEmployeeServices employeeServices;
	
	@GetMapping(path = "/list")
	@Override
	public List<DtoEmployee> findallEmployees() {
		// TODO Auto-generated method stub
		return employeeServices.findallEmployees();
	}
	
	@GetMapping(path = "/list/{id}")
	@Override
	public DtoEmployee findEmployeeById(@PathVariable(name = "id") Long id) {
		
		
		
		
		return employeeServices.findEmployeeById(id);
	}
	
	
	
	
	
	

}
