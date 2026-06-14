package com.agencia.atividade02.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.agencia.atividade02.model.Destino;
import com.agencia.atividade02.repository.DestinoRepository;

@Service
public class DestinoService {

    @Autowired
    private DestinoRepository destinoRepository;

    public Destino cadastrarDestino(Destino destino) {
        return destinoRepository.save(destino);
    }

    public List<Destino> listarDestinos() {
        return destinoRepository.findAll();
    }

    public Destino buscarPorId(Long id) {
        return destinoRepository.findById(id).orElse(null);
    }

    public List<Destino> pesquisarDestino(String termo) {

    return destinoRepository
            .findByNomeContainingIgnoreCaseOrLocalizacaoContainingIgnoreCase(
                    termo,
                    termo);
    }

    public boolean excluirDestino(Long id) {

        if (destinoRepository.existsById(id)) {
            destinoRepository.deleteById(id);
            return true;
        }

    return false;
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

        return destinoRepository.save(destino);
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

        return destinoRepository.save(destino);
    }

}