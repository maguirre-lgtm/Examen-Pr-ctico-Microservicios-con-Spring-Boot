package com.examen.productos.service;

import com.examen.productos.entity.Producto;

import java.util.List;

public interface ProductoService {

    List<Producto> listar();

    Producto buscarPorId(Long id);

    Producto guardar(Producto producto);
}
