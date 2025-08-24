package com.YusufZiya.Services;

import java.util.List;

import com.YusufZiya.dto.DtoEmployee;
import com.YusufZiya.entites.Employee;

public interface IEmployeeServices {
	
	public List<DtoEmployee> findallEmployees();
	public DtoEmployee findEmployeeById(Long id);
	
	

}
