package com.YusufZiya.Repository;

import org.hibernate.sql.exec.internal.JdbcCallParameterRegistrationImpl;
import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.YusufZiya.entites.Adress;
import com.YusufZiya.entites.Customer;


@Repository
public interface AddressRepository extends  JpaRepository<Adress, Long>{
	
	

}
