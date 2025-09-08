package com.estudo_noite.relacionamento_jpa.service;

import com.estudo_noite.relacionamento_jpa.domain.Categoria;
import com.estudo_noite.relacionamento_jpa.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<Categoria> listarCategoria() {
        return categoriaRepository.findAll();
    }

}
