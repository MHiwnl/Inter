package com.example.Estrela.Service;

import com.example.Estrela.Entity.*;
import com.example.Estrela.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class FatoServicoService {

    @Autowired
    private FatoServicoRepository repository;

    @Autowired
    private ClienteRepository clienteRepo;

    @Autowired
    private PrestadorRepository prestadorRepo;

    @Autowired
    private LocalizacaoRepository localizacaoRepo;

    @Autowired
    private TempoRepository tempoRepo;

    public FatoServico criar(FatoServico servico) {

        Cliente cliente = clienteRepo.findById(servico.getCliente().getId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        Prestador prestador = prestadorRepo.findById(servico.getPrestador().getId())
                .orElseThrow(() -> new RuntimeException("Prestador não encontrado"));

        Localizacao localizacao = localizacaoRepo.findById(servico.getLocalizacao().getId_localizacao())
                .orElseThrow(() -> new RuntimeException("Localização não encontrado"));

        Tempo tempo = tempoRepo.findById(servico.getTempo().getId_tempo())
                .orElseThrow(() -> new RuntimeException("Tempo de serviço não encontrado"));

        servico.setCliente(cliente);
        servico.setPrestador(prestador);
        servico.setLocalizacao(localizacao);
        servico.setTempo(tempo);

        servico.setStatus("AGENDADO");

        return repository.save(servico);
    }

    public List<FatoServico> listar() {
        return repository.findAll();
    }

    public FatoServico cancelar(Long id) {
        FatoServico servico = repository.findById(id).orElseThrow();
        servico.setStatus("CANCELADO");
        return repository.save(servico);
    }

    public FatoServico confirmar(Long id) {
        FatoServico servico = repository.findById(id).orElseThrow();
        servico.setStatus("CONCLUIDO");
        return repository.save(servico);
    }

    public FatoServico avaliar(Long id, Integer nota) {
        if (nota < 1 || nota > 5) {
            throw new RuntimeException("Nota deve ser entre 1 e 5");
        }
        FatoServico servico = repository.findById(id).orElseThrow();

        servico.setAvaliacao(nota);
        repository.save(servico);

        Long idPrestador = servico.getPrestador().getId();

        List<FatoServico> servicos = repository.findByPrestadorId(idPrestador);

        double media = servicos.stream()
                .filter(s -> s.getAvaliacao() != null)
                .mapToInt(FatoServico::getAvaliacao)
                .average()
                .orElse(0);

        Prestador prestador = servico.getPrestador();
        prestador.setNota_media(BigDecimal.valueOf(media));

        prestadorRepo.save(prestador);

        return servico;
    }

    public List<FatoServico> buscarPorCidade(String cidade) {
        return repository.findByLocalizacao_Cidade(cidade);
    }


}