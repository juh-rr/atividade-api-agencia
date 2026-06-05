package com.agencia.atividade02.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.agencia.atividade02.model.Destino;

@Service
public class DestinoService {

    private List<Destino> destinos = new ArrayList<>();

    private Long nextId = 1L;

    public Destino cadastrarDestino(Destino destino) {

        destino.setId(nextId++);
        destinos.add(destino);
        return destino;
    }

    public List<Destino> listarDestinos() {
        return destinos;
    }

    public Destino buscarPorId(Long id) {
        for (Destino destino : destinos) {
            if (destino.getId().equals(id)) {
                return destino;
            }
        }
        return null;
    }

    public List<Destino> pesquisarDestino(String termo) {

        List<Destino> resultados = new ArrayList<>();

        for (Destino destino : destinos) {

            if (destino.getNome().toLowerCase().contains(termo.toLowerCase())
                    || destino.getLocalizacao().toLowerCase().contains(termo.toLowerCase())) {

                resultados.add(destino);
            }
        }

        return resultados;
    }

    public boolean excluirDestino(Long id) {
        return destinos.removeIf(destino -> destino.getId().equals(id));
    }

    public Destino avaliarDestino(Long id, int nota) {

        if (nota < 1 || nota > 10) {
            throw new IllegalArgumentException("A nota deve ser entre 1 e 10.");
        }

        Destino destino = buscarPorId(id);

        if (destino == null) {
            throw new IllegalArgumentException("Destino não encontrado.");
        }

        Double somaNotas = destino.getNotaMedia() * destino.getQuantidadeAvaliacoes();

        somaNotas += nota;

        destino.setQuantidadeAvaliacoes(
            destino.getQuantidadeAvaliacoes() + 1);

        destino.setNotaMedia(
            somaNotas / destino.getQuantidadeAvaliacoes());

        return destino;
    }

    public Destino atualizarDestino(Long id, Destino novoDestino) {

        Destino destino = buscarPorId(id);

         if (destino == null) {
            throw new IllegalArgumentException("Destino não encontrado.");
        }

        if (novoDestino.getNome() != null) {
            destino.setNome(novoDestino.getNome());
        }

        if (novoDestino.getLocalizacao() != null) {
            destino.setLocalizacao(novoDestino.getLocalizacao());
        }

        if (novoDestino.getDescricao() != null) {
            destino.setDescricao(novoDestino.getDescricao());
        }

        return destino;
    }

}