package com.utp.monolitico.controller;

import com.utp.monolitico.model.Alumno;
import com.utp.monolitico.service.AlumnoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alumnos")
public class AlumnoController {

    @Autowired
    private AlumnoService alumnoService;

    // Obtener todos los alumnos
    // URL: http://localhost:8080/api/alumnos
    @GetMapping
    public List<Alumno> obtenerTodos() {
        return alumnoService.listarAlumnos();
    }

    // Crear un nuevo alumno
    @PostMapping
    public Alumno guardar(@RequestBody Alumno alumno) {
        return alumnoService.guardarAlumno(alumno);
    }

    // Obtener un alumno por ID
    @GetMapping("/{id}")
    public Alumno obtenerPorId(@PathVariable Long id) {
        return alumnoService.buscarPorId(id);
    }

    // Eliminar un alumno
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        alumnoService.eliminarAlumno(id);
    }
}