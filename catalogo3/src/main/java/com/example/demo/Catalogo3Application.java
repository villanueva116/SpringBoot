package com.example.demo;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.exception.CatalogoException;
import com.example.demo.model.Categoria;
import com.example.demo.model.Producto;
import com.example.demo.service.ProductService;

@SpringBootApplication
public class Catalogo3Application implements CommandLineRunner{

    private static final String AYUDA = """
            Comandos disponibles:
              listar <TODO|CATEGORIA>
              stock
              agregar <CODIGO> <NOMBRE> <CATEGORIA> <PRECIO> <STOCK>
              editar <CODIGO> <NOMBRE> <PRECIO> <STOCK>
              eliminar <CODIGO>
              descuento <CATEGORIA> <PORCENTAJE>
            """ + "Categorías: " + Categoria.categoriasPermitidas();

    private final ProductService productService;

    public Catalogo3Application(ProductService productService) {
        this.productService = productService;
    }
    
	public static void main(String[] args) {
		SpringApplication.run(Catalogo3Application.class, args);
	}
	
	public void run(String...args) {
		if (args.length == 0) {
            iniciarMenu();
        } else {
            ejecutar(args);
        }
	}
	
    private void iniciarMenu() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n" + AYUDA + "\n  salir");
            System.out.print("> ");
            String linea = scanner.nextLine().trim();
            if (linea.isEmpty()) {
                continue;
            }
            if (linea.equalsIgnoreCase("salir")) {
                break;
            }
            ejecutar(linea.split("\\s+"));
        }
        System.out.println("¡Hasta luego!");
    }
    
    private void ejecutar(String... args) {
        try {
            switch (args[0].toLowerCase()) {
                case "listar" -> listar(args);
                case "stock" -> stock(args);
                case "agregar" -> agregar(args);
                case "editar" -> editar(args);
                case "eliminar" -> eliminar(args);
                case "descuento" -> descuento(args);
                default -> System.out.println("El comando '" + args[0] + "' no existe.\n" + AYUDA);
            }
        } catch (CatalogoException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void listar(String[] args) {
        validarArgumentos(args, 2);
        if (args[1].equalsIgnoreCase("TODO")) {
            imprimir(productService.listar());
        } else {
            imprimir(productService.listarPorCategoria(Categoria.normalizar(args[1])));
        }
    }

    private void stock(String[] args) {
        validarArgumentos(args, 1);
        System.out.printf("%-20s %-12s %5s%n", "NOMBRE", "CATEGORIA", "STOCK");
        productService.listarConStock().forEach(p ->
                System.out.printf("%-20s %-12s %5d%n", p.getNombre(), p.getCategoria(), p.getStock()));
    }

    private void agregar(String[] args) {
        validarArgumentos(args, 6);
        Producto nuevo = productService.agregar(args[1], args[2], Categoria.normalizar(args[3]),
                aDecimal(args[4]), aEntero(args[5]));
        System.out.println("Producto agregado:");
        imprimir(List.of(nuevo));
    }

    private void editar(String[] args) {
        validarArgumentos(args, 5);
        Producto editado = productService.editar(args[1], args[2], aDecimal(args[3]), aEntero(args[4]));
        System.out.println("Producto editado:");
        imprimir(List.of(editado));
    }

    private void eliminar(String[] args) {
        validarArgumentos(args, 2);
        Producto eliminado = productService.eliminar(args[1]);
        System.out.println("Producto eliminado: " + eliminado.getNombre());
    }

    private void descuento(String[] args) {
        validarArgumentos(args, 3);
        List<Producto> productos = productService.aplicarDescuento(Categoria.normalizar(args[1]), aDecimal(args[2]));
        System.out.println("Descuento de " + args[2] + "% aplicado:");
        imprimir(productos);
    }

    private void validarArgumentos(String[] args, int cantidad) {
        if (args.length != cantidad) {
            throw new CatalogoException("Argumentos incorrectos para '" + args[0] + "'.\n" + AYUDA);
        }
    }

    private BigDecimal aDecimal(String valor) {
        try {
            return new BigDecimal(valor);
        } catch (NumberFormatException e) {
            throw new CatalogoException("'" + valor + "' no es un número válido.");
        }
    }

    private int aEntero(String valor) {
        try {
            return Integer.parseInt(valor);
        } catch (NumberFormatException e) {
            throw new CatalogoException("'" + valor + "' no es un número entero válido.");
        }
    }

    private void imprimir(List<Producto> productos) {
        if (productos.isEmpty()) {
            System.out.println("No hay productos.");
            return;
        }
        System.out.printf("%-6s %-20s %-12s %12s %5s%n", "CODIGO", "NOMBRE", "CATEGORIA", "PRECIO", "STOCK");
        productos.forEach(p -> System.out.printf("%-6s %-20s %-12s %12.2f %5d%n",
                p.getCodigo(), p.getNombre(), p.getCategoria(), p.getPrecio(), p.getStock()));
    }
}
