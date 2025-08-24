package com.YusufZiya.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.YusufZiya.Services.IHomeService;
import com.YusufZiya.controller.IHomeController;
import com.YusufZiya.dto.DtoHome;

@RestController
@RequestMapping( "/rest/api/home")
public class HomeControllerimpl implements IHomeController {
	
	
	@Autowired
	private IHomeService homeService;
	
	
	@GetMapping(path = "/{id}")
	@Override
	public DtoHome findByhomeId(@PathVariable(name =  "id") Long id) {
		// TODO Auto-generated method stub
		return homeService.findByhomeId(id);
	}
	
	
	

}
