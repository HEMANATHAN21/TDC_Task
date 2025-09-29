package com.tdc.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.tdc.dao.CheckListDao;
import com.tdc.entity.CheckList;
import com.tdc.exception.DataNotFoundEx;
import com.tdc.repo.CheckListRepo;
import com.tdc.util.ResponseStructure;

@Service
public class CheckListService 
{
	@Autowired
	CheckListDao cLDao;
	@Autowired
	CheckListRepo cLr;
	

	public ResponseEntity<ResponseStructure<CheckList>> saveCheckList(CheckList checkList)
	{
		
		CheckList checkListNew = cLDao.saveCheckList(checkList);
		if(checkListNew != null)
		{
			ResponseStructure<CheckList> structure = new ResponseStructure<>();
			structure.setMessage("CheckList Created");
			structure.setStatus(HttpStatus.CREATED.value());
			structure.setData(checkListNew);
			return new ResponseEntity<ResponseStructure<CheckList>>(structure,HttpStatus.CREATED);
		}
		return null;
	}
	
	public ResponseEntity<ResponseStructure<CheckList>> findCheckListById(int checkListId)
	{
		CheckList checkList = cLDao.findCheckListById(checkListId);
		if(checkList != null)
		{
			ResponseStructure<CheckList> structure = new ResponseStructure<>();
			structure.setMessage("CheckList Founded");
			structure.setStatus(HttpStatus.FOUND.value());
			structure.setData(checkList);
			return new ResponseEntity<ResponseStructure<CheckList>>(structure,HttpStatus.FOUND);
		}
		throw new DataNotFoundEx("CheckList Not Found In given ID : "+checkListId);

	}
	
	public ResponseEntity<ResponseStructure<CheckList>> deleteCheckList(int checkListId)
	{
		CheckList checkList = cLDao.findCheckListById(checkListId);
		if(checkList != null)
		{
			CheckList deletedCheckList = cLDao.deleteCheckList(checkListId);
			if(deletedCheckList != null)
			{
				ResponseStructure<CheckList> structure = new ResponseStructure<>();
				structure.setMessage("CheckList Deleted");
				structure.setStatus(HttpStatus.OK.value());
				structure.setData(deletedCheckList);
				return new ResponseEntity<ResponseStructure<CheckList>>(structure,HttpStatus.OK);
			}
			return null; // Not deleted
		}
		throw new DataNotFoundEx("CheckList Not Found In given ID : "+checkListId);
	}
	
	public ResponseEntity<ResponseStructure<CheckList>> updateCheckList(CheckList checkList, int CheckListId)
	{
		CheckList checkListfind = cLDao.findCheckListById(CheckListId);
		if(checkListfind != null)
		{
			CheckList updateCheckList = cLDao.updateCheckList(checkList, CheckListId);
			if(updateCheckList != null)
			{
				ResponseStructure<CheckList> structure = new ResponseStructure<>();
				structure.setMessage("CheckList Updated");
				structure.setStatus(HttpStatus.OK.value());
				structure.setData(updateCheckList);
				return new ResponseEntity<ResponseStructure<CheckList>>(structure,HttpStatus.OK);
			}
			return null; //Not updated
		}
		throw new DataNotFoundEx("CheckList Not Found In given ID : "+CheckListId);
	}
}
