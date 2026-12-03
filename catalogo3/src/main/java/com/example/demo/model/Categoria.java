package com.example.demo.model;

import java.util.Arrays;
import java.util.stream.Collectors;

import com.example.demo.exception.CategoriaInvalidaException;

public enum Categoria {
	ELECTRONICA,
	ROPA,
	HOGAR,
	ALIMENTOS,
	DEPORTES;
	
	public static Categoria normalizar(String valor) {
		if (valor ==null) {
			throw new CategoriaInvalidaException(valor);
		}
		
		String txtNormalizado = valor.trim().toUpperCase();
		
		return Arrays.stream(values())
				.filter(categoria -> categoria.name().equals(txtNormalizado))
				.findFirst()
				.orElseThrow(() -> new CategoriaInvalidaException(valor)); 
	}
	
	public static String categoriasPermitidas() {
		return  Arrays.toString(values());
	}
}
