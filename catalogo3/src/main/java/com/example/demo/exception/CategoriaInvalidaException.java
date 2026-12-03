package com.example.demo.exception;

import com.example.demo.model.Categoria;

public class CategoriaInvalidaException extends CatalogoException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public CategoriaInvalidaException(String valor) {
		super("La categoria %s no existe. categorias validas: %s"
				.formatted(valor, Categoria.categoriasPermitidas())
				);
	}
}
