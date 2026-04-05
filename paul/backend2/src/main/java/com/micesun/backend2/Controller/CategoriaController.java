package com.micesun.backend2.Controller;
import com.micesun.backend2.entity.Categoria;
import com.micesun.backend2.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {
    @Autowired
    private CategoriaService service;

    @GetMapping
    public List<Categoria> listar() { return service.listarTodas(); }

    @PostMapping
    public Categoria crear(@RequestBody Categoria categoria) { return service.guardar(categoria); }
}