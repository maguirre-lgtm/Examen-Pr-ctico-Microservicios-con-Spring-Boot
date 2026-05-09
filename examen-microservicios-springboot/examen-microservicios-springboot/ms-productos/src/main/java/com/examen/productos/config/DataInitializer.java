package com.examen.productos.config;

import com.examen.productos.entity.Producto;
import com.examen.productos.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initProductos(ProductoRepository productoRepository) {
        return args -> {
            if (productoRepository.count() == 0) {
                productoRepository.save(new Producto(null, "Laptop Lenovo", "Laptop para desarrollo", 850.50, 10, true));
                productoRepository.save(new Producto(null, "Mouse Logitech", "Mouse inalambrico", 25.99, 30, true));
                productoRepository.save(new Producto(null, "Teclado Mecanico", "Teclado para programacion", 75.00, 15, true));
            }
        };
    }
}
