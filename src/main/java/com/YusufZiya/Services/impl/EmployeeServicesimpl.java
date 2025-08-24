package com.YusufZiya.Services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.YusufZiya.Repository.EmployeeRepository;
import com.YusufZiya.Services.IEmployeeServices;
import com.YusufZiya.dto.DtoDepartment;
import com.YusufZiya.dto.DtoEmployee;
import com.YusufZiya.entites.Department;
import com.YusufZiya.entites.Employee;

@Service
public class EmployeeServicesimpl implements IEmployeeServices {
	
	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public List<DtoEmployee> findallEmployees() {
		List<DtoEmployee> dtoEmployeeList=new ArrayList<>();
		// TODO Auto-generated method stub
		
		List<Employee>  employeList=employeeRepository.findAll();
		if (employeList !=null && !employeList.isEmpty()) {
			for (Employee employee : employeList) {
				DtoEmployee dtoEmployee=new DtoEmployee();
				BeanUtils.copyProperties(employee, dtoEmployee);
				dtoEmployee.setDepartment(new DtoDepartment(employee.getDepartment().getId(),employee.getDepartment().getDepartmentName()));
				
				dtoEmployeeList.add(dtoEmployee);
			}
			
		}
		return dtoEmployeeList;
	}

	

	@Override
	public DtoEmployee findEmployeeById(Long id) {
		
		DtoEmployee dtoEmployee=new DtoEmployee();
		
		Optional<Employee> optional=employeeRepository.findById(id);
		
		if (!optional.isEmpty() && optional != null) {
			
			Employee employee=optional.get();
			
			
			BeanUtils.copyProperties(employee, dtoEmployee);
			dtoEmployee.setDepartment(new DtoDepartment(employee.getDepartment().getId(),employee.getDepartment().getDepartmentName()));
			
			
			return dtoEmployee;
			
			
			
			
			
			
			
		}
		return null;
		
		
		
		
		
		
		
		
		
	}

	
   
}
