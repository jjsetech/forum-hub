package com.jjsetech.forumhub.controller;

import com.jjsetech.forumhub.controller.springdoc.InterfaceSpringDocAutenticacao;
import com.jjsetech.forumhub.domain.usuario.DadosAutenticacao;
import com.jjsetech.forumhub.domain.usuario.Usuario;
import com.jjsetech.forumhub.domain.usuario.UsuarioService;
import com.jjsetech.forumhub.infra.security.TokenJWT;
import com.jjsetech.forumhub.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AutenticacaoController implements InterfaceSpringDocAutenticacao {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity efetuarLogin(@RequestBody @Valid DadosAutenticacao usuario) {

        var vazio = usuarioService.bancoInicilizado();

        if (!vazio) {

            var token = new UsernamePasswordAuthenticationToken(usuario.login(), usuario.senha());
            var autentication = authenticationManager.authenticate(token);
            var tokenJWT = tokenService.gerarToken((Usuario) autentication.getPrincipal());

            return ResponseEntity.ok(new TokenJWT(tokenJWT));
        }else {

            return ResponseEntity.badRequest().body("Banco de dados não inicializado!");

        }
    }
}
