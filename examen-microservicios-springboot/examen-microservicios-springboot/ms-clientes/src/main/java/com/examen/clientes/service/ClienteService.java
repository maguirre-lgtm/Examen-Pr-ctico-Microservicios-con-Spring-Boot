package com.examen.clientes.service;

import com.examen.clientes.entity.Cliente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ClienteService {

    Page<Cliente> listar(Pageable pageable);

    Cliente buscarPorId(Long id);

    List<Cliente> buscarPorNombreOEmail(String valor);

    Cliente guardar(Cliente cliente);

    Cliente actualizar(Long id, Cliente cliente);

    Cliente actualizarEstado(Long id, Boolean estado);

    void eliminar(Long id);
}
