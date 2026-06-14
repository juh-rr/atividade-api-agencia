package com.agencia.atividade02.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agencia.atividade02.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByNomeUsuario(String nomeUsuario);
}