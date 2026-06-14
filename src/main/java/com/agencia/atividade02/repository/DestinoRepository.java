package com.agencia.atividade02.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agencia.atividade02.model.Destino;

public interface DestinoRepository extends JpaRepository<Destino, Long> {

    List<Destino> findByNomeContainingIgnoreCaseOrLocalizacaoContainingIgnoreCase(
            String nome,
            String localizacao);
}