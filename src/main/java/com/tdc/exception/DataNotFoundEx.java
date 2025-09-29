package com.tdc.exception;

public class DataNotFoundEx extends RuntimeException
{
	String message;

	public String getMessage() {
		return message;
	}

	public DataNotFoundEx(String message) {
		super();
		this.message = message;
	}
	
	
	

}
