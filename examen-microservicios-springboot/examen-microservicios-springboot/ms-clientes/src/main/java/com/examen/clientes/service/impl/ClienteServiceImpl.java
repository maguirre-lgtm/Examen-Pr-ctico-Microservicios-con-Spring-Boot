package com.examen.clientes.service.impl;

import com.examen.clientes.entity.Cliente;
import com.examen.clientes.exception.ClienteNotFoundException;
import com.examen.clientes.repository.ClienteRepository;
import com.examen.clientes.service.ClienteService;
import com.examen.clientes.validations.ClienteValidation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteValidation clienteValidation;

    public ClienteServiceImpl(ClienteRepository clienteRepository, ClienteValidation clienteValidation) {
        this.clienteRepository = clienteRepository;
        this.clienteValidation = clienteValidation;
    }

    @Override
    public Page<Cliente> listar(Pageable pageable) {
        return clienteRepository.findAll(pageable);
    }

    @Override
    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNotFoundException("No existe un cliente con ID: " + id));
    }

    @Override
    public List<Cliente> buscarPorNombreOEmail(String valor) {
        return clienteRepository.findByNombreContainingIgnoreCaseOrEmailContainingIgnoreCase(valor, valor);
    }

    @Override
    public Cliente guardar(Cliente cliente) {
        clienteValidation.validarClienteNuevo(cliente);
        if (cliente.getEstado() == null) {
            cliente.setEstado(true);
        }
        return clienteRepository.save(cliente);
    }

    @Override
    public Cliente actualizar(Long id, Cliente cliente) {
        Cliente clienteActual = buscarPorId(id);
        clienteValidation.validarEmailActualizacion(id, cliente.getEmail());

        clienteActual.setNombre(cliente.getNombre());
        clienteActual.setEmail(cliente.getEmail());
        clienteActual.setTelefono(cliente.getTelefono());
        clienteActual.setDireccion(cliente.getDireccion());
        clienteActual.setEstado(cliente.getEstado());

        return clienteRepository.save(clienteActual);
    }

    @Override
    public Cliente actualizarEstado(Long id, Boolean estado) {
        Cliente clienteActual = buscarPorId(id);
        clienteActual.setEstado(estado);
        return clienteRepository.save(clienteActual);
    }

    @Override
    public void eliminar(Long id) {
        Cliente cliente = buscarPorId(id);
        clienteRepository.delete(cliente);
    }
}
