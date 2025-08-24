package com.YusufZiya.Configuration;

import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
@ConfigurationProperties(prefix = "app")
public class GlobalProperties {
	
	private List<Server> servers;
	
	
	
}
