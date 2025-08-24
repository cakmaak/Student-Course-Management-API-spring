package com.YusufZiya.controller;

import java.util.List;

import com.YusufZiya.dto.DtoEmployee;

public interface IEmployeeController {
	
	public List<DtoEmployee> findallEmployees();
	public DtoEmployee findEmployeeById(Long id);

}
