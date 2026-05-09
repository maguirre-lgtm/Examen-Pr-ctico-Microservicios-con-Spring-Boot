package com.examen.clientes.config;

import com.examen.clientes.entity.Cliente;
import com.examen.clientes.repository.ClienteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initClientes(ClienteRepository clienteRepository) {
        return args -> {
            if (clienteRepository.count() == 0) {
                clienteRepository.save(new Cliente(null, "Juan Perez", "juan@gmail.com", "0999999999", "Quito", true));
                clienteRepository.save(new Cliente(null, "Maria Lopez", "maria@gmail.com", "0988888888", "Guayaquil", true));
                clienteRepository.save(new Cliente(null, "Carlos Vera", "carlos@gmail.com", "0977777777", "Cuenca", true));
            }
        };
    }
}
