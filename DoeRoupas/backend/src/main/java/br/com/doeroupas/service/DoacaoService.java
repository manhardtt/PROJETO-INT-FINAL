package br.com.doeroupas.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import br.com.doeroupas.entity.Doacao;
import br.com.doeroupas.repository.DoacaoRepository;

@Service
public class DoacaoService {

    private final DoacaoRepository repository;

    public DoacaoService(DoacaoRepository repository) {
        this.repository = repository;
    }

    public Doacao salvar(Doacao doacao) {
        return repository.save(doacao);
    }

    public List<Doacao> listar() {
        return repository.findAll();
    }

    public Doacao buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doação não encontrada"));
    }

    public Doacao atualizar(Long id, Doacao dados) {
        Doacao doacao = buscarPorId(id);
        doacao.setNomeDoador(dados.getNomeDoador());
        doacao.setTipoRoupa(dados.getTipoRoupa());
        doacao.setQuantidade(dados.getQuantidade());
        return repository.save(doacao);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}