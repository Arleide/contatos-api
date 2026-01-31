package com.techdevbrazil.contatosapi.service;

import com.techdevbrazil.contatosapi.exception.ContatoException;
import com.techdevbrazil.contatosapi.model.Contato;
import com.techdevbrazil.contatosapi.repository.ContatosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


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

        if (contato.getCelular().length() > 1) {
            throw new ContatoException("Celular é dddsfsfsfsdsf");
        }

        return  repository.save(contato);
    }


}
