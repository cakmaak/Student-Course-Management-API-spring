package com.YusufZiya.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.YusufZiya.entites.Room;

import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoHome {
	private Long id;
	
	
	
	private BigDecimal price;
	
	
	private List<DtoRoom> rooms =new ArrayList<>();

}
