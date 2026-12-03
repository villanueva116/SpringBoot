package com.example.demo.exception;

public class CatalogoException extends RuntimeException{

	/**
	 me salia advertencia del serial pero no termine de entender
	 */
	private static final long serialVersionUID = 1L; 

	public CatalogoException(String msg) {
		super(msg);
	}
}
