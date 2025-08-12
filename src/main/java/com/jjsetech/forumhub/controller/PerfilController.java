package com.jjsetech.forumhub.controller;

import com.jjsetech.forumhub.controller.springdoc.InterfaceSpringDocPerfil;
import com.jjsetech.forumhub.domain.perfil.DadosDetalhePerfil;
import com.jjsetech.forumhub.domain.perfil.PerfilService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("perfis")
public class PerfilController implements InterfaceSpringDocPerfil {

    @Autowired
    PerfilService perfilSevice;

    @GetMapping
    public ResponseEntity<Page<DadosDetalhePerfil>> listarTodos(@PageableDefault(size = 3)Pageable pageable){
        var page = perfilSevice.listar(pageable);
        return ResponseEntity.ok(page);
    }
}
