package com.utp.monolitico.service;

import com.utp.monolitico.model.Alumno;
import com.utp.monolitico.repository.AlumnoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlumnoService {

    @Autowired
    private AlumnoRepository alumnoRepository;




    // Método para listar todos los alumnos
    public List<Alumno> listarAlumnos() {
        return alumnoRepository.findAll();
    }

    // Método para guardar un alumno
    public Alumno guardarAlumno(Alumno alumno) {
        return alumnoRepository.save(alumno);
    }

    // Método para buscar por ID
    public Alumno buscarPorId(Long id) {
        return alumnoRepository.findById(id).orElse(null);
    }

    // Método para eliminar
    public void eliminarAlumno(Long id) {
        alumnoRepository.deleteById(id);
    }
}