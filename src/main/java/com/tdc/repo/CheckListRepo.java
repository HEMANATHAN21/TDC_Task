package com.tdc.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tdc.entity.CheckList;

public interface CheckListRepo extends JpaRepository<CheckList, Integer>
{

}
