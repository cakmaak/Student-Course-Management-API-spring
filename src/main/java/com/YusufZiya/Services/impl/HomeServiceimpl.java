package com.YusufZiya.Services.impl;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.YusufZiya.Repository.HomeRepository;
import com.YusufZiya.Services.IHomeService;
import com.YusufZiya.dto.DtoHome;
import com.YusufZiya.dto.DtoRoom;
import com.YusufZiya.entites.Home;
import com.YusufZiya.entites.Room;

@Service
public class HomeServiceimpl implements IHomeService {
	
	
	@Autowired
	private HomeRepository homeRepository ;

	@Override
	public DtoHome findByhomeId(Long id) {
		
		DtoHome dtoHome =new DtoHome();
		
		Optional<Home> optional = homeRepository.findById(id);
		if (optional.isEmpty()) {
			return null;
			
		}
		
		
		Home dbhome =optional.get();
		List<Room> dbRooms =optional.get().getRooms();
		
		BeanUtils.copyProperties(dbhome, dtoHome);
		if (dbRooms!=null && !dbRooms.isEmpty()) {
			for (Room room : dbRooms) {
				DtoRoom dtoRoom=new DtoRoom();
				BeanUtils.copyProperties(room, dtoRoom);
				dtoHome.getRooms().add(dtoRoom);
				
				
			}
			
			
			
		}
		return dtoHome;
		
		
		
				
		
		
	}

}
