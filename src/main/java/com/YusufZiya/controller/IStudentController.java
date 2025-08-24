package com.YusufZiya.controller;

import java.util.List;
import java.util.Optional;

import com.YusufZiya.dto.DtoStudent;
import com.YusufZiya.dto.DtoStudentIU;
import com.YusufZiya.entites.Student;

public interface IStudentController  {
	
	public DtoStudent saveStudent(DtoStudentIU dtoStudentIU);
	public List<DtoStudent> getAllStudents();
	public DtoStudent idStudent(Integer id);
	public void deletebyId(Integer id);
	public DtoStudent UpdateStudent(Integer id,DtoStudentIU dtoStudentIU);
	
}
