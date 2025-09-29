package com.tdc.dto;

import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
public class AuthRequest 
{
	private String userName;
	private String userPassword;

}
