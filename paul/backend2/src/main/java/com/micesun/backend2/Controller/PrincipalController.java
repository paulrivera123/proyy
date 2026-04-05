package com.micesun.backend2.Controller;

import com.micesun.backend2.entity.Profesor;
import com.micesun.backend2.repository.ProfesorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/profesores")
public class PrincipalController {


    @Autowired
    private ProfesorRepository profesorRepository;

    @PostMapping
    public Profesor crearProfesor(@RequestBody Profesor profesor) {
        return profesorRepository.save(profesor);
    }
}