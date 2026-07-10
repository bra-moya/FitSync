package com.gimnasio.gestion_gimnasio.service;

import com.gimnasio.gestion_gimnasio.model.Producto;
import java.util.List;

public interface ProductoService {
    List<Producto> listarProductos();
    Producto guardarProducto(Producto producto);
    Producto obtenerProductoPorId(Long id);
    void eliminarProducto(Long id);
}
