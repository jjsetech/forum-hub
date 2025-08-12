package com.jjsetech.forumhub.controller;

import com.jjsetech.forumhub.controller.springdoc.InterfaceSpringDocInicializaBancoDeDados;
import com.jjsetech.forumhub.domain.usuario.UsuarioService;
import com.jjsetech.forumhub.infra.security.TokenJWT;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inicializarBancoDeDados")
public class InicializaBancoDeDadosController implements InterfaceSpringDocInicializaBancoDeDados {


    @Autowired
    UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity inicializaBanco(){

        var empty = usuarioService.bancoInicilizado();

        if (empty) {
            return ResponseEntity.ok(new TokenJWT(usuarioService.inicializaBanco()));
        }else {
            return ResponseEntity.badRequest().body("Banco de dados inicializado! Por favor entre com a credenciais cadastradas!");
        }
    }
}
