package com.techdevbrazil.contatosapi.repository;

import com.techdevbrazil.contatosapi.model.Contato;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.UUID;

public interface ContatosRepository extends JpaRepository<Contato, UUID> {

    Page<Contato> findByNomeContainingIgnoreCase(String nome, Pageable pageable);

}
