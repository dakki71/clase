package com.utp.maybach.controller;

import com.utp.maybach.model.Auto;
import com.utp.maybach.repository.AutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/autos")
@CrossOrigin(origins = "*") 
public class AutoController {
    @Autowired
    private AutoRepository autoRepository;

    @GetMapping
    public List<Auto> listar() {
        return autoRepository.findAll();
    }
}
