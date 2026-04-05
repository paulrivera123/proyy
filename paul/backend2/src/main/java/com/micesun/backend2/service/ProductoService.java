package com.micesun.backend2.service;


import com.micesun.backend2.entity.ProductoEntity;
import com.micesun.backend2.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository repository;

    public List<ProductoEntity> listarTodos() {
        return repository.findAll();
    }

    public ProductoEntity guardar(ProductoEntity producto) {
        return repository.save(producto);
    }

    public ProductoEntity actualizar(Long id, ProductoEntity datosNuevos) {
        return repository.findById(id).map(p -> {
            p.setNombre(datosNuevos.getNombre());
            p.setPrecio(datosNuevos.getPrecio());
            return repository.save(p);
        }).orElseThrow(() -> new RuntimeException("No existe el producto"));
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    // Nuevo método para filtrar productos
    public List<ProductoEntity> filtrarProductos(Double precioMax, String nombre) {
        if (precioMax != null && nombre != null) {
            return repository.findByPrecioLessThanEqualAndNombreContainingIgnoreCase(precioMax, nombre);
        }
        if (precioMax != null) {
            return repository.findByPrecioLessThanEqual(precioMax);
        }
        if (nombre != null) {
            return repository.findByNombreContainingIgnoreCase(nombre);
        }
        return repository.findAll();
    }
    public ProductoEntity buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + id));
    }
}