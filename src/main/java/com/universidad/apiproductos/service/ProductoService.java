package com.universidad.apiproductos.service;

import com.universidad.apiproductos.model.Producto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Servicio que gestiona la colección de productos en memoria.
 * Actúa como capa de negocio entre el controlador y los datos.
 */
@Service
public class ProductoService {

    // Contador autoincremental para IDs
    private final AtomicLong contador = new AtomicLong(3);

    // Colección en memoria inicializada con datos de ejemplo
    private final List<Producto> productos = new ArrayList<>(List.of(
            new Producto(1L, "Laptop",  "Laptop 15 pulgadas",   1299.99),
            new Producto(2L, "Mouse",   "Mouse inalámbrico",       29.99)
    ));

    /** Retorna todos los productos. */
    public List<Producto> obtenerTodos() {
        return new ArrayList<>(productos);
    }

    /** Busca un producto por su ID. Retorna Optional vacío si no existe. */
    public Optional<Producto> buscarPorId(Long id) {
        return productos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    /**
     * Guarda un producto.
     * - Si no tiene ID (o ID = null), le asigna uno nuevo → creación.
     * - Si tiene ID y ya existe, lo reemplaza → actualización.
     */
    public Producto guardar(Producto producto) {
        if (producto.getId() == null) {
            // Nuevo producto: asignar ID
            producto.setId(contador.getAndIncrement());
            productos.add(producto);
        } else {
            // Actualizar existente
            productos.removeIf(p -> p.getId().equals(producto.getId()));
            productos.add(producto);
        }
        return producto;
    }

    /**
     * Elimina el producto con el ID indicado.
     * Lanza RuntimeException si no existe (capturada por GlobalExceptionHandler).
     */
    public void eliminar(Long id) {
        boolean eliminado = productos.removeIf(p -> p.getId().equals(id));
        if (!eliminado) {
            throw new RuntimeException("Producto no encontrado: " + id);
        }
    }
}
