package com.agencia.atividade02.model;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nomeUsuario;

    @Column(nullable = false)
    private String senha;

    @Column(nullable = false)
    private String funcao;

    public Usuario() {
    }

    public Usuario(Long id, String nomeUsuario, String senha, String funcao) {
        this.id = id;
        this.nomeUsuario = nomeUsuario;
        this.senha = senha;
        this.funcao = funcao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return nomeUsuario;
    }

    public void setUsername(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public String getPassword() {
        return senha;
    }

    public void setPassword(String senha) {
        this.senha = senha;
    }

    public String getRole() {
        return funcao;
    }

    public void setRole(String funcao) {
        this.funcao = funcao;
    }
}