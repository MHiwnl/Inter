package com.example.Estrela.Controller;

import com.example.Estrela.repository.ClienteRepository;
import com.example.Estrela.repository.PrestadorRepository;
import com.example.Estrela.repository.FatoServicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private PrestadorRepository prestadorRepository;

    @Autowired
    private FatoServicoRepository fatoServicoRepository;

    @GetMapping("/dashboard")
    public String dashboard() {
        long clientes = clienteRepository.count();
        long prestadores = prestadorRepository.count();
        long servicos = fatoServicoRepository.count();

        return "Clientes: " + clientes +
               " | Prestadores: " + prestadores +
               " | Serviços: " + servicos;
    }
}
