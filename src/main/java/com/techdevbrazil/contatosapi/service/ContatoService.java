package com.techdevbrazil.contatosapi.service;

import com.techdevbrazil.contatosapi.model.Contato;
import com.techdevbrazil.contatosapi.repository.ContatosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;


@RequiredArgsConstructor
@Service
public class ContatoService {

    private final ContatosRepository repository;

    public Page<Contato> listarTodos(int page, int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("nome").descending()
        );

        return repository.findAll(pageable);
    }

    public Page<Contato> listarPorNome(String nome, int page, int size) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("nome").ascending()
        );

        return  repository.findByNomeContainingIgnoreCase(nome, pageable);
    }

    public Contato salvar(Contato contato) {
        return  repository.save(contato);
    }


}
