package com.YusufZiya.controller.impl;

import java.nio.channels.NonReadableChannelException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.YusufZiya.Configuration.DataSource;
import com.YusufZiya.Configuration.GlobalProperties;
import com.YusufZiya.Configuration.Server;

@RestController
@RequestMapping("rest/api/property")
public class PropertySourceController {
	
	@Autowired
	private GlobalProperties globalProperties;
	
	
	@GetMapping("/datasource")
	public DataSource getDataSource() {
		
	
		return null;
	}
	
	@GetMapping(value = "/getServers")
	public List<Server> getServers(){
		return globalProperties.getServers();
	}
	
	
	

}
