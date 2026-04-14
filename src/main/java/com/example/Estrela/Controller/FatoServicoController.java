package com.example.Estrela.Controller;

import com.example.Estrela.Entity.FatoServico;
import com.example.Estrela.Service.FatoServicoService;
import com.example.Estrela.repository.FatoServicoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class FatoServicoController {

    @Autowired
    private FatoServicoService service;
    @Autowired
    private FatoServicoRepository fatoServicoRepository;

    @PostMapping
    public FatoServico criar(@RequestBody FatoServico servico) {
        return service.criar(servico);
    }

    @GetMapping
    public List<FatoServico> listar() {
        return service.listar();
    }

    @PutMapping("/{id}/cancelar")
    public FatoServico cancelar(@PathVariable Long id) {
        return service.cancelar(id);
    }

    @PutMapping("/{id}/confirmar")
    public FatoServico confirmar(@PathVariable Long id) {
        return service.confirmar(id);
    }

    @PutMapping("/{id}/avaliar")
    public FatoServico avaliar(@PathVariable Long id, @RequestBody Map<String, Integer> body) {
        Integer nota = body.get("avaliacao");
        return service.avaliar(id, nota);
    }

    @GetMapping("/buscar")
    public List<FatoServico> buscarPorCidade(@RequestParam String cidade) {
        return service.buscarPorCidade(cidade);
    }

    @GetMapping("/carteira")
    public Map<String, Object> carteira() {
        Map<String, Object> dados = new HashMap<>();
        dados.put("saldo", 0);
        return dados;
    }
    @GetMapping("/historico/{clienteId}")
    public List<FatoServico> historicoCliente(@PathVariable Long clienteId) {
        return fatoServicoRepository.findByClienteId(clienteId);
    }
}
