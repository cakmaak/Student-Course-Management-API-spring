package com.YusufZiya.dto;

import java.sql.Date;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DtoStudentIU {
	
	@NotEmpty(message = "First name boş bırakılmaz")
	@Size(min = 3, max = 10, message = "First name 3 ile 10 karakter arasında olmalı")
	private String firstName;
	
	
	@Size(min = 3,max = 30)
	private String lastName;
	
	
	
	private Date birthOfDate;
	
	@Email(message = "email formatında bir string giriniz")
	private String email;
	
	@Size(min = 11,max = 11,message = "Tckn 11 haneli olmalıdır")
	@NotEmpty(message = "Tckn alanı boş olamaz")
	private String tckn;


}
