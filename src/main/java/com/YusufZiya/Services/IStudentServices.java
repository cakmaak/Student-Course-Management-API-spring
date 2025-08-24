package com.YusufZiya.Services;

import java.security.PublicKey;
import java.util.List;
import java.util.Optional;

import com.YusufZiya.dto.DtoStudent;
import com.YusufZiya.dto.DtoStudentIU;
import com.YusufZiya.entites.Student;

public interface IStudentServices {
	public DtoStudent saveStudent(DtoStudentIU student);
	public List<DtoStudent> getAllStudents();
	public DtoStudent findallbyID(Integer id);
	public void deletebyId(Integer id);
	public DtoStudent updateStudent(Integer id,DtoStudentIU dtoStudentIU);
		
	
}
