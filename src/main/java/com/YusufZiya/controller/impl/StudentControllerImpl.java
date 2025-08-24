package com.YusufZiya.controller.impl;

import java.util.List;

import java.util.Optional;
import java.util.jar.Attributes.Name;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.YusufZiya.Services.IStudentServices;
import com.YusufZiya.Services.impl.StudentServicesimpl;
import com.YusufZiya.controller.IStudentController;
import com.YusufZiya.dto.DtoStudent;
import com.YusufZiya.dto.DtoStudentIU;
import com.YusufZiya.entites.Student;

import jakarta.validation.Valid;




@RestController
@RequestMapping("/rest/api/student")
public class StudentControllerImpl  implements IStudentController{
	
	
	@Autowired
	private IStudentServices studentServices;
	
	
	@PostMapping(path = "/save")
	@Override
	public DtoStudent saveStudent(@RequestBody @Valid DtoStudentIU dtoStudentIU) {
		// TODO Auto-generated method stub
		return studentServices.saveStudent(dtoStudentIU);
	}
	
	@GetMapping(path = "/list" )
	@Override
	public List<DtoStudent> getAllStudents() {
		// TODO Auto-generated method stub
		return studentServices.getAllStudents();
	}
	
	@GetMapping(path = "/list/{id}")
	@Override
	public DtoStudent idStudent(@PathVariable(name = "id",required = true) Integer id) {
		// TODO Auto-generated method stub
		return studentServices.findallbyID(id);
	}

	
	@DeleteMapping(path = "/del/{id}")
	@Override
	public void deletebyId(@PathVariable(name = "id",required = true) Integer id) {
		studentServices.deletebyId(id);
		
	}
	
	
	@PutMapping(path = "/update/{id}")
	@Override
	public DtoStudent UpdateStudent(@PathVariable(name = "id",required = true)Integer id, @RequestBody  DtoStudentIU dtoStudentIU) {
		// TODO Auto-generated method stub
		return studentServices.updateStudent(id, dtoStudentIU);
	}
	
	
	
	
	
	
	
	
	
	

}
