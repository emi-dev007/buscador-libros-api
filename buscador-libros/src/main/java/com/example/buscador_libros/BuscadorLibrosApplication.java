package com.example.buscador_libros;

import com.example.buscador_libros.DTO.LibroDTO;
import com.example.buscador_libros.DTO.RespuestaDTO;
import com.example.buscador_libros.model.Libro;
import com.example.buscador_libros.service.GuttendexService;
import com.example.buscador_libros.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class BuscadorLibrosApplication implements CommandLineRunner {

	@Autowired
	private GuttendexService guttendexService;

	@Autowired
	private LibroService libroService;

	public static void main(String[] args) {
		SpringApplication.run(BuscadorLibrosApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Scanner teclado = new Scanner(System.in);
		int opc = -1;

		do {
			System.out.println("=== LIBRERIA GUTTENDEX ===");
			System.out.println("""
					1. Buscar libro en Guttendex y guardar
					2. Listar todos los libros guardados
					0. Salir
					""");
			opc = Integer.parseInt(teclado.nextLine());

			switch (opc){
				case 1 -> buscarYGuardar(teclado);
				case 2 -> listarLibros();
				case 0 -> System.out.println("Saliendo de la aplicacion...");
				default -> System.out.println("Opcion invalida");
			}
		}while (opc!=0);
	}
	private void buscarYGuardar(Scanner teclado){
		System.out.println("Ingresa titulo del libro: ");
		String titulo = teclado.nextLine();
		try {
			RespuestaDTO respuestaDTO = guttendexService.buscarLibros(titulo);

			if ((respuestaDTO.getResults()==null) || respuestaDTO.getResults().isEmpty()){
				System.out.println("No se encontraron libros");
				return;
			}
			System.out.println("\nLibros encontrados:");
			for (int i = 0; i<respuestaDTO.getResults().size();i++){
				LibroDTO libro = respuestaDTO.getResults().get(i);
				System.out.println(i+1 + "- " + libro.getTitle());
				if (!libro.getAuthors().isEmpty()){
					System.out.println(" Autor: " + libro.getAuthors().get(0).getName());
				}
			}
			System.out.println("\n Cual libro desea guardar?(numero): ");
			int indice = Integer.parseInt(teclado.nextLine());

			if (indice >= 0 && indice < respuestaDTO.getResults().size()){
				LibroDTO libroSeleccionado = respuestaDTO.getResults().get(indice);
				Libro libroGuardado = libroService.guardarLibro(libroSeleccionado);
				System.out.println("Libro guardado: " + libroGuardado.getTitulo());
			}else {
				System.out.println("Opcion no valida");
			}
		}catch (Exception e){
			System.out.println("Error: " + e.getMessage());
		}
	}
	private void listarLibros(){
		List<Libro> libros = libroService.listarLibros();

		if (libros.isEmpty()){
			System.out.println("No hay libros guardados.");
			return;
		}

		System.out.println("\nLIBROS GUARDADOS:");
		libros.forEach(libro -> {
			System.out.println("- " + libro.getTitulo());
			System.out.println(" Autor: " + libro.getAutor().getNombre());
			System.out.println(" Idioma: " + libro.getIdioma());
			System.out.println(" Descargas: " + libro.getDescargas());
			System.out.println();
		});
	}
}

