package com.tdc.dao;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;


import com.tdc.entity.CheckList;
import com.tdc.repo.CheckListRepo;

@Repository
public class CheckListDao 
{
	@Autowired
	CheckListRepo cLRepo;
	
	public CheckList saveCheckList(CheckList checkList)
	{
		return cLRepo.save(checkList);
	}
	
	public CheckList findCheckListById(int checkListId)
	{
		Optional<CheckList> optionalCheckList = cLRepo.findById(checkListId);
		if(optionalCheckList.isPresent())
			return optionalCheckList.get();
		return null;
	}
	
	public CheckList deleteCheckList(int checkListId)
	{
		CheckList checkList = findCheckListById(checkListId);
		cLRepo.delete(checkList);
		return checkList;
	}
	
	public CheckList updateCheckList(CheckList checkList, int checkListId)
	{
		CheckList exCheckList = findCheckListById(checkListId);
		if(exCheckList != null)
		{
			checkList.setId(checkListId);
			return cLRepo.save(checkList);
		}
		return null;
	}
}
