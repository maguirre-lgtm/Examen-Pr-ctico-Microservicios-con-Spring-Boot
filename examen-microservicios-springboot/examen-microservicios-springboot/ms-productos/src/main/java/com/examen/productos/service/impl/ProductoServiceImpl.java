package com.examen.productos.service.impl;

import com.examen.productos.entity.Producto;
import com.examen.productos.exception.ProductoNotFoundException;
import com.examen.productos.repository.ProductoRepository;
import com.examen.productos.service.ProductoService;
import com.examen.productos.validations.ProductoValidation;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final ProductoValidation productoValidation;

    public ProductoServiceImpl(ProductoRepository productoRepository, ProductoValidation productoValidation) {
        this.productoRepository = productoRepository;
        this.productoValidation = productoValidation;
    }

    @Override
    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    @Override
    public Producto buscarPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException("No existe un producto con ID: " + id));
    }

    @Override
    public Producto guardar(Producto producto) {
        productoValidation.validarProducto(producto);
        if (producto.getEstado() == null) {
            producto.setEstado(true);
        }
        return productoRepository.save(producto);
    }
}
