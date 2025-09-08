package com.estudo_noite.relacionamento_jpa.service;

import com.estudo_noite.relacionamento_jpa.domain.Pessoa;
import com.estudo_noite.relacionamento_jpa.repository.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PessoaService {

    @Autowired
    private PessoaRepository pessoaRepository;

    public Pessoa salvar(Pessoa pessoa) {
        return pessoaRepository.save(pessoa);
    }

    public List<Pessoa> listarPessoas() {
        return pessoaRepository.findAll();
    }

    public void removerPessoa(Long id) throws Exception {
        Pessoa pessoa = buscarPessoaPorId(id);
        pessoaRepository.delete(pessoa);
    }

    public Pessoa atualizarPessoa(Long id, Pessoa pessoa) throws Exception {
        Pessoa pessoaSalva = buscarPessoaPorId(id);
        pessoaSalva.setNome(pessoa.getNome());
        pessoaSalva.setEndereco(pessoa.getEndereco());

        return pessoaRepository.save(pessoaSalva);
    }

    private Pessoa buscarPessoaPorId(Long id) throws Exception {
        return pessoaRepository.findById(id).orElseThrow(() -> new Exception("Pessoa não encontrada."));
    }
}
