package com.tdc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tdc.entity.CheckList;
import com.tdc.service.CheckListService;
import com.tdc.util.ResponseStructure;

@RestController
@RequestMapping("/api/checklists")
public class CheckListController 
{
	@Autowired
	CheckListService cLService;
	
	@PostMapping("/add")
	public ResponseEntity<ResponseStructure<CheckList>> saveCheckList(@RequestBody CheckList checkList)
	{
		return cLService.saveCheckList(checkList);
	}
	
	@GetMapping("/get/{checkListId}")
	public ResponseEntity<ResponseStructure<CheckList>> findCheckListId(@PathVariable int checkListId)
	{
		return cLService.findCheckListById(checkListId);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<CheckList>> findCheckListById(@RequestParam int checkListId)
	{
		return cLService.findCheckListById(checkListId);
	}
	
	@DeleteMapping
	public ResponseEntity<ResponseStructure<CheckList>> deleteCheckList(@RequestParam int checkListId)
	{
		return cLService.deleteCheckList(checkListId);
	}
	
	@PutMapping
	public ResponseEntity<ResponseStructure<CheckList>> updateCheckList(@RequestBody CheckList checkList,@RequestParam int checkListId)
	{
		return cLService.updateCheckList(checkList, checkListId);
	}
}
