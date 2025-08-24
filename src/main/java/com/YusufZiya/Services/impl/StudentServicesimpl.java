package com.YusufZiya.Services.impl;

import java.beans.BeanProperty;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.YusufZiya.Repository.StudentRepository;
import com.YusufZiya.Services.IStudentServices;
import com.YusufZiya.dto.DtoCourse;
import com.YusufZiya.dto.DtoStudent;
import com.YusufZiya.dto.DtoStudentIU;
import com.YusufZiya.entites.Course;
import com.YusufZiya.entites.Student;


@Service
public class StudentServicesimpl implements IStudentServices {
	
	@Autowired
	private StudentRepository studentRepository;
	
	
	@Override
	public DtoStudent saveStudent(DtoStudentIU dtostudentIU) {
		DtoStudent responseDtoStudent=new DtoStudent();
		Student student=new Student();
		BeanUtils.copyProperties(dtostudentIU, student);
		// TODO Auto-generated method stub
		Student dbStudent=studentRepository.save(student);
		BeanUtils.copyProperties(dbStudent, responseDtoStudent);
		return responseDtoStudent;
		
	}


	@Override
	public List<DtoStudent> getAllStudents() {
		// TODO Auto-generated method stub
		List<DtoStudent> dtoList=new ArrayList<>();
		
		List<Student> studentList=studentRepository.findAllStudents();
		for (Student student : studentList) {
			DtoStudent dtoStudent=new DtoStudent();
			BeanUtils.copyProperties(student, dtoStudent);
			dtoList.add(dtoStudent);
			
			
		}
		
		return dtoList;
	}


	@Override
	public DtoStudent findallbyID(Integer id) {
		
		DtoStudent dtoStudent=new DtoStudent();
		Optional<Student> optional=studentRepository.findById(id);
		if(optional.isEmpty()) {
		
		return null;
		
	}
		Student dbStudent=optional.get();
		BeanUtils.copyProperties(dbStudent, dtoStudent);
		
		if (dbStudent.getCourses()!=null && !dbStudent.getCourses().isEmpty()) {
			for (Course course : dbStudent.getCourses()) {
				DtoCourse dtoCourse=new DtoCourse();
				BeanUtils.copyProperties(course, dtoCourse);
				dtoStudent.getCourses().add(dtoCourse);
				
			}
			
			
			
		}
		return dtoStudent;
		
		
		
		
	}


	@Override
	public void deletebyId(Integer id) {
		
		Optional<Student> optional=studentRepository.findById(id);
		if (optional.isPresent()) {
			studentRepository.delete(optional.get());
			
			
		}
		else {
			System.out.println("bu ıd ye sahip öğrenci bulunamadı...");
	}
		
		
		
	}


	@Override
	public DtoStudent updateStudent(Integer id,DtoStudentIU dtoStudentIU) {
//		// TODO Auto-generated method stub
//		DtoStudent dtoStudent=findallbyID(id);
//		if (dtoStudent != null) {
//			dtoStudent.setFirstName(UpdateStudent.getFirstName());
//			dtoStudent.setLastName(UpdateStudent.getLastName());
//			dtoStudent.setBirthOfDate(UpdateStudent.getBirthOfDate());
//			return studentRepository.save(dbStudent);
//			
//		}
//		
		Optional<Student> optional= studentRepository.findById(id);
		if (optional.isPresent()) {
			Student dbStudent =optional.get();
			dbStudent.setFirstName(dtoStudentIU.getFirstName());
			dbStudent.setLastName(dtoStudentIU.getLastName());
			dbStudent.setBirthOfDate(dtoStudentIU.getBirthOfDate());
			studentRepository.save(dbStudent);
			DtoStudent dtoStudent=new DtoStudent();
			BeanUtils.copyProperties(dbStudent, dtoStudent);
			return dtoStudent;
			
			
			
		}
		return null;
		
		
	

	
	}


	
		
		
		
	}


	
		
			
			
		
		
	

		
		
		
		
		
		
	


	

	


