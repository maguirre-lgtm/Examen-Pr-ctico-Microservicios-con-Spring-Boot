package com.examen.clientes.validations;

import com.examen.clientes.entity.Cliente;
import com.examen.clientes.repository.ClienteRepository;
import org.springframework.stereotype.Component;

@Component
public class ClienteValidation {

    private final ClienteRepository clienteRepository;

    public ClienteValidation(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public void validarClienteNuevo(Cliente cliente) {
        if (clienteRepository.existsByEmailIgnoreCase(cliente.getEmail())) {
            throw new IllegalArgumentException("Ya existe un cliente registrado con el email: " + cliente.getEmail());
        }
    }

    public void validarEmailActualizacion(Long id, String email) {
        clienteRepository.findByEmailIgnoreCase(email).ifPresent(clienteExistente -> {
            if (!clienteExistente.getId().equals(id)) {
                throw new IllegalArgumentException("El email ya esta siendo utilizado por otro cliente");
            }
        });
    }
}
