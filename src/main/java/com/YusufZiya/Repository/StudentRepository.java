package com.YusufZiya.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.YusufZiya.entites.Student;
@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
	
	
	@Query(value="from Student",nativeQuery = false)
	List<Student> findAllStudents();
	
}
