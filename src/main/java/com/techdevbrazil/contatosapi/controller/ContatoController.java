package com.techdevbrazil.contatosapi.controller;

import com.techdevbrazil.contatosapi.model.Contato;
import com.techdevbrazil.contatosapi.service.ContatoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Contatos")
@RequiredArgsConstructor
@RestController
@RequestMapping("/contatos")
public class ContatoController {

    private final ContatoService service;

    @GetMapping
    public ResponseEntity<Page<Contato>> listarTodos(
            @RequestParam int page,
            @RequestParam int size
    ) {
        return  ResponseEntity.ok(service.listarTodos(page, size));
    }

    @GetMapping("/nome")
    public ResponseEntity<Page<Contato>> listarPorNome(
            @RequestParam(required = false) String nome,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return  ResponseEntity.ok(service.listarPorNome(nome, page, size));
    }

    @PostMapping
    public ResponseEntity<Contato> salvar(@RequestBody Contato contato) {
        return  ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(contato));
    }


}
