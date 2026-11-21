package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.function.*;
import java.util.Comparator;

@SpringBootApplication
public class CatalogoApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(CatalogoApplication.class, args);

	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		Random rand = new Random();
		
		List<String> categorias = List.of("ELECTRONICA", "COMIDA", "JUGUETES");

		List<Productos> productos = IntStream.rangeClosed(1, 5)
				.mapToObj(i -> new Productos(
						"" + i, 
						"item" + i, 
						categorias.get(rand.nextInt(categorias.size())), 																					
						rand.nextDouble(10000), Integer.valueOf(rand.nextInt(100))
						))
				.collect(Collectors.toList());

		productos.stream()
			.filter(e-> e.getStock()>0)
			.filter(e->e.getCategoria().equals("ELECTRONICA"))
			.forEach(n-> n.setPrecio(n.getPrecio() * 0.85));
		
		productos.sort(Comparator.comparing(Productos::getPrecio, Comparator.reverseOrder())
			.thenComparing(Productos::getNombre));
		
		productos.forEach(System.out::println);

		
	}

}
