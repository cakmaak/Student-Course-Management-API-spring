package com.YusufZiya.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.YusufZiya.entites.Home;

@Repository
public interface HomeRepository extends JpaRepository<Home, Long> {
	

}
