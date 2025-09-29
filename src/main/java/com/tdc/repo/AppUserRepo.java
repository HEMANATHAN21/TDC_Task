package com.tdc.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.tdc.entity.AppUser;

public interface AppUserRepo extends JpaRepository<AppUser, Integer> 
{
//	@Query("select a from AppUser a where a.userName=?1")
//	public AppUser findByUsername(String userName);
	
	@Query("select a from AppUser a where a.userName=?1")
	Optional<AppUser> findByUsername(String userName);

}
