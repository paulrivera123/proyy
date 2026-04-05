package com.micesun.backend2.Controller;

import com.micesun.backend2.entity.ProductoEntity;
import com.micesun.backend2.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoService service;

    @GetMapping
    public List<ProductoEntity> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public ProductoEntity crear(@RequestBody ProductoEntity producto) {
        return service.guardar(producto);
    }

    @PutMapping("/{id}")
    public ProductoEntity editar(@PathVariable Long id,
                                 @RequestBody ProductoEntity producto) {
        return service.actualizar(id, producto);
    }

    @DeleteMapping("/{id}")
    public void borrar(@PathVariable Long id) {
        service.eliminar(id);
        service.eliminar(id);
    }
    // Path Param: Para traer un producto específico por ID
    // Ejemplo: http://localhost:8080/api/productos/5
    @GetMapping("/{id}")
    public ProductoEntity obtenerUno(@PathVariable Long id) {
        return service.buscarPorId(id); // Este método ya lo tenías del CRUD básico
    }
}