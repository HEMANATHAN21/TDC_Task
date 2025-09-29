package com.tdc.entity;


import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;



@Entity
@Table
@Component
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CheckList 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String checkListType;
	private String machineNo;
	private String mouldNo;
	private String partName;
	private String partNumber;
	private String workOrder;
	private String shift;
	private String productionDate;
	private String productionTime;
	private String status;
	private String checkedBy;
	private String reviewedBy;
	private String action;

}
