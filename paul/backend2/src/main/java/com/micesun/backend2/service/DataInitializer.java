package com.micesun.backend2.service;
import com.micesun.backend2.entity.Estudiante;
import com.micesun.backend2.repository.EstudianteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

@Component // Importante: Sin esto, Spring ignora la clase
public class DataInitializer implements CommandLineRunner {

    @Autowired // Le pide a Spring que traiga al "Mesero" (Repository)
    private EstudianteRepository estudianteRepository;

    @Override
    public void run(String... args) throws Exception {
        // 1. Creamos el objeto en la memoria de Java (Transient)
        Estudiante nuevoEstudiante = new Estudiante("Alfredo Martinez", "martinez@correo.com");

        // 2. Usamos el repositorio para mandarlo a Docker
        estudianteRepository.save(nuevoEstudiante);

        // 3. Confirmación
        System.out.println("----------------------------------------------");
        System.out.println("¡ÉXITO: Estudiante guardado en PostgreSQL!");
        System.out.println("----------------------------------------------");
    }
}