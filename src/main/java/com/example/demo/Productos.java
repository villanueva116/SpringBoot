package com.example.demo;

public class Productos {

	//Attributes
	private String codigo;
	private String nombre;
	private String categoria;
	private double precio;
	private Integer stock;
	
	//Constructor
	public Productos(String codigo, String nombre, String categoria, double precio, Integer stock) {
		this.codigo = codigo;
		this.nombre = nombre;
		this.categoria = categoria;
		this.precio = precio;
		this.stock = stock;
	}
	
	//getters
	public String getCodigo() {return codigo;}
	public String getNombre() {return nombre;}
	public String getCategoria() {return categoria;}
	public double getPrecio() {return precio;}
	public Integer getStock() {return stock;}
	
	//setters
	public void setCodigo(String codigo) {this.codigo = codigo;}
	public void setNombre(String nombre) {this.nombre = nombre;}
	public void setCategoria(String categoria) {this.categoria = categoria;}
	public void setPrecio(double precio) {this.precio = precio;}
	public void setStock(Integer stock) {this.stock = stock;}
	
	@Override
	public String toString() {
		return String.format("%-5s | %-5s | %-10s | %.2f | %d", codigo, nombre, categoria, precio, stock);
	}
	
	
}
