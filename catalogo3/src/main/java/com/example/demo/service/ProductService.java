package com.example.demo.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Service;

import com.example.demo.model.Categoria;
import com.example.demo.model.Producto;
import com.example.demo.exception.CatalogoException;

@Service
public class ProductService {

	private static final BigDecimal CIEN = BigDecimal.valueOf(100);
	private static final int DECIMALES = 2;
	
    private static final Comparator<Producto> ORDEN_PRECIO_DESC_NOMBRE =
            Comparator.comparing(Producto::getPrecio).reversed()
                    .thenComparing(Producto::getNombre);

    private final List<Producto> productos = new ArrayList<>(List.of(
            new Producto("P001", "Laptop", Categoria.ELECTRONICA, new BigDecimal("15000.00"), 10),
            new Producto("P002", "Audífonos", Categoria.ELECTRONICA, new BigDecimal("1200.00"), 0),
            new Producto("P003", "Smartphone", Categoria.ELECTRONICA, new BigDecimal("8500.00"), 25),
            new Producto("P004", "Tablet", Categoria.ELECTRONICA, new BigDecimal("8500.00"), 7),
            new Producto("P005", "Playera", Categoria.ROPA, new BigDecimal("250.00"), 50),
            new Producto("P006", "Licuadora", Categoria.HOGAR, new BigDecimal("950.00"), 12),
            new Producto("P007", "Café en grano", Categoria.ALIMENTOS, new BigDecimal("180.00"), 40),
            new Producto("P008", "Balón", Categoria.DEPORTES, new BigDecimal("450.00"), 0)
    ));
    
    public List<Producto> listar(){
    	return filtrar(producto ->true);
    }
    
    public List<Producto> listarPorCategoria(Categoria categoria){
    	return filtrar(producto -> producto.getCategoria() == categoria);
    }
    
    public List<Producto> listarConStock(){
    	return filtrar(producto-> producto.getStock()> 0);
    }
    
    public Producto agregar(String codigo, String nombre, Categoria categoria, BigDecimal precio, int stock) {
        if (codigo.isBlank()) {
            throw new CatalogoException("El código es obligatorio.");
        }
        if (productos.stream().anyMatch(producto -> producto.getCodigo().equalsIgnoreCase(codigo))) {
            throw new CatalogoException("Ya existe un producto con el código '" + codigo + "'.");
        }
        validar(nombre, precio, stock);
        Producto nuevo = new Producto(codigo.toUpperCase(), nombre, categoria, redondear(precio), stock);
        productos.add(nuevo);
        return nuevo;
    }

    public Producto editar(String codigo, String nombre, BigDecimal precio, int stock) {
        Producto producto = buscar(codigo);
        validar(nombre, precio, stock);
        producto.setNombre(nombre);
        producto.setPrecio(redondear(precio));
        producto.setStock(stock);
        return producto;
    }

    public Producto eliminar(String codigo) {
        Producto producto = buscar(codigo);
        productos.remove(producto);
        return producto;
    }
    
    
    
    public List<Producto> aplicarDescuento(Categoria categoria, BigDecimal porcentaje){
    	if (porcentaje.compareTo(BigDecimal.ZERO) <= 0 || porcentaje.compareTo(CIEN) >= 0) {
            throw new CatalogoException("El porcentaje debe ser mayor a 0 y menor a 100.");
        }
    	
    	BigDecimal multiplicador = CIEN.subtract(porcentaje).divide(CIEN);
    	
    	List<Producto> productosFiltrados = listarPorCategoria(categoria);
    	
    	productosFiltrados.forEach(producto -> producto.setPrecio(producto.getPrecio().multiply(multiplicador)));
    	
    	return productosFiltrados;
    }
    
    private Producto buscar(String codigo) {
        return productos.stream()
                .filter(producto -> producto.getCodigo().equalsIgnoreCase(codigo))
                .findFirst()
                .orElseThrow(() -> new CatalogoException("No existe un producto con el código '" + codigo + "'."));
    }

    private List<Producto> filtrar(Predicate<Producto> condicion) {
        return productos.stream()
                .filter(condicion)
                .sorted(ORDEN_PRECIO_DESC_NOMBRE)
                .toList();
    }
    
    private BigDecimal redondear(BigDecimal valor) {
        return valor.setScale(DECIMALES, RoundingMode.HALF_UP);
    }
    
    private void validar(String nombre, BigDecimal precio, int stock) {
    	if (nombre.isBlank()) {
    		throw new CatalogoException("El producto tiene que tener un nombre valido");
    	}
    	if (precio.compareTo(BigDecimal.ZERO) <=0 ) {
    		throw new CatalogoException("El precio tiene que ser mayor a 0");
    	}
    	if (stock < 0) {
    		throw new CatalogoException("El stock no puede ser negativo");
    	}
    }
}
