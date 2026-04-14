package com.example.Estrela.Controller;

import com.example.Estrela.Entity.Prestador;
import com.example.Estrela.repository.PrestadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prestadores")
public class PrestadorController {

    @Autowired
    private PrestadorRepository repository;

    @PostMapping
    public Prestador criar(@RequestBody Prestador prestador) {
        return repository.save(prestador);
    }

    @GetMapping
    public List<Prestador> listar() {
        return repository.findAll();
    }
}
