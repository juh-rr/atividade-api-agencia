package com.agencia.atividade02.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.agencia.atividade02.model.Destino;
import com.agencia.atividade02.service.DestinoService;

@RestController
@RequestMapping("/destinos")
public class DestinoController {

    @Autowired
    private DestinoService destinoService;

    @GetMapping
    public List<Destino> listarDestinos() {
        return destinoService.listarDestinos();
    }

    @PostMapping
    public Destino cadastrarDestino(@RequestBody Destino destino) {
        return destinoService.cadastrarDestino(destino);
    }

    @GetMapping("/pesquisar")
    public List<Destino> pesquisarDestino(@RequestParam String termo) {
        return destinoService.pesquisarDestino(termo);
    }

    @GetMapping("/{id}")
    public Destino buscarPorId(@PathVariable Long id) {
        return destinoService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public String excluirDestino(@PathVariable Long id) {

        boolean removido = destinoService.excluirDestino(id);

        if (removido) {
            return "Destino removido com sucesso.";
        }

        return "Destino não encontrado.";
    }

    @PatchMapping("/{id}/avaliar")
    public Destino avaliarDestino(
            @PathVariable Long id,
            @RequestParam int nota) {

        return destinoService.avaliarDestino(id, nota);
    }

    @PutMapping("/{id}")
    public Destino atualizarDestino(
        @PathVariable Long id,
        @RequestBody Destino destino) {

    return destinoService.atualizarDestino(id, destino);
    }
}