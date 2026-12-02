package br.com.doeroupas.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.doeroupas.entity.Doacao;
import br.com.doeroupas.service.DoacaoService;

@CrossOrigin
@RestController
@RequestMapping("/doacoes")
public class DoacaoController {

    private final DoacaoService service;

    public DoacaoController(DoacaoService service) {
        this.service = service;
    }

    @PostMapping
    public Doacao salvar(@RequestBody Doacao doacao) {
        return service.salvar(doacao);
    }

    @GetMapping
    public List<Doacao> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Doacao buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Doacao atualizar(@PathVariable Long id, @RequestBody Doacao doacao) {
        return service.atualizar(id, doacao);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}