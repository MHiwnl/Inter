package com.example.Estrela.repository;

import com.example.Estrela.Entity.FatoServico;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FatoServicoRepository extends JpaRepository<FatoServico, Long> {
    List<FatoServico> findByLocalizacao_Cidade(String cidade);
    long countByStatus(String status);
    List<FatoServico> findByPrestadorId(Long id);
    List<FatoServico> findByClienteId(Long id);
    
}
