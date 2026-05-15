package com.webbackend.ac2.controller;

import com.webbackend.ac2.dto.VacinacaoRequest;
import com.webbackend.ac2.model.Vacinacao;
import com.webbackend.ac2.service.VacinacaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vacinacoes")
@RequiredArgsConstructor
public class VacinacaoController {
    private final VacinacaoService vacinacaoService;

    @PostMapping
    public Vacinacao criar(@RequestBody VacinacaoRequest request) {
        return vacinacaoService.criar(request);
    }

    @GetMapping
    public List<Vacinacao> listar() {
        return vacinacaoService.listar();
    }

    @GetMapping("/{id}")
    public Vacinacao buscar(@PathVariable Long id) {
        return vacinacaoService.buscar(id);
    }

    @PutMapping("/{id}")
    public Vacinacao atualizar(@PathVariable Long id, @RequestBody VacinacaoRequest request) {
        return vacinacaoService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        vacinacaoService.deletar(id);
    }

}
