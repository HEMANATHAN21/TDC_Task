package com.tdc.dao;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tdc.entity.AppUser;
import com.tdc.repo.AppUserRepo;

@Repository
public class AppUserDao 
{
	@Autowired
	AppUserRepo aURepo;
	
	public AppUser saveAppUser(AppUser user)
	{
		return aURepo.save(user);
	}
	
	public AppUser findUserById(int userId)
	{
		Optional<AppUser> optionalUser = aURepo.findById(userId);
		if(optionalUser.isPresent())
			return optionalUser.get();
		return null;
	}
	
	public AppUser deleteAppUser(int userId)
	{
		AppUser user = findUserById(userId);
		aURepo.delete(user);
		return user;
	}
	
	public AppUser updateAppUser(AppUser user, int userId)
	{
		AppUser exUser = findUserById(userId);
		if(exUser != null)
		{
			user.setUserId(userId);
			return aURepo.save(user);
		}
		return null;
	}
	
//	public AppUser findByUsername(String userName)
//	{
//		return aURepo.findByUsername(userName);
//		
//	}
}
