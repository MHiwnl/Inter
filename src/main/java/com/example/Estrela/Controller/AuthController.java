package com.example.Estrela.Controller;

import com.example.Estrela.DTO.LoginRequest;
import com.example.Estrela.Entity.Cliente;
import com.example.Estrela.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private ClienteRepository clienteRepository;

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        Cliente cliente = clienteRepository
                .findByEmail(request.getEmail())
                .orElse(null);

        if (cliente == null) {
            return "Usuário não encontrado";
        }

        if (!cliente.getSenha().equals(request.getSenha())) {
            return "Senha inválida";
        }

        return "Login realizado com sucesso!";
    }
}