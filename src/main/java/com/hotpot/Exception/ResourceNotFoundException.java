package com.hotpot.Exception;

public class ResourceNotFoundException extends Exception {

	public ResourceNotFoundException(){
		super("resource not found exception");
	}

	public ResourceNotFoundException(String message) {
		super(message);
	}
}
