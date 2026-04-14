package com.example.Estrela.Controller;

import com.example.Estrela.repository.FatoServicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/relatorio")
public class RelatorioController {

    @Autowired
    private FatoServicoRepository repository;

    @GetMapping
    public Map<String, Object> relatorio() {

        Map<String, Object> dados = new HashMap<>();

        dados.put("totalServicos", repository.count());

        dados.put("agendados", repository.countByStatus("AGENDADO"));
        dados.put("cancelados", repository.countByStatus("CANCELADO"));
        dados.put("concluidos", repository.countByStatus("CONCLUIDO"));

        return dados;
    }
}