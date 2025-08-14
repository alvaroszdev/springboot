package com.almacen.gestionalmacen;

import com.almacen.gestionalmacen.model.Producto;
import com.almacen.gestionalmacen.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GestionalmacenApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestionalmacenApplication.class, args);
	}

	@Bean
	public CommandLineRunner initData(ProductoRepository productoRepository) {
		return args -> {
			productoRepository.save(new Producto("Crema Facial", 19.99));
			productoRepository.save(new Producto("Acelerador Bronceado", 14.50));
			productoRepository.save(new Producto("Sérum Antiarrugas", 29.90));
			System.out.println("✅ Productos insertados en la base de datos");
		};
	}
}
