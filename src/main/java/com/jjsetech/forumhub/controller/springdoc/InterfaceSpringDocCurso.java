package com.jjsetech.forumhub.controller.springdoc;

import com.jjsetech.forumhub.curso.DadosAtualizarCurso;
import com.jjsetech.forumhub.domain.curso.DadosCadastroCurso;
import com.jjsetech.forumhub.domain.curso.DadosDetalhamentoCurso;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.util.UriComponentsBuilder;

@Tag(name = "Curso")
@SecurityRequirement(name = "bearer-key")
public interface InterfaceSpringDocCurso {

    @Operation(summary = "Cadastra Curso no ForumHub.")
    @ApiResponse(responseCode = "204", description = "Curso cadastrado com sucesso.")
    public ResponseEntity<DadosDetalhamentoCurso> cadastar(@RequestBody @Valid DadosCadastroCurso dadoscadastroCurso, UriComponentsBuilder uriBilder);

    @Operation(summary = "Lista todos os Curso cadastrados no ForumHub.")
    @ApiResponse(responseCode = "200", description = "Retorna lista com todos os Cursos.")
    public ResponseEntity<Page<DadosDetalhamentoCurso>> Listar(@PageableDefault(size = 3, sort = {"nome"}) Pageable pageable);

    @Operation(summary = "Atualizar dados do Curso.")
    @ApiResponse(responseCode = "200", description = "Curso atualizdo com sucesso.")
    public ResponseEntity<DadosDetalhamentoCurso> atualizar(@RequestBody @Valid DadosAtualizarCurso dadosAtualizaCursoCurso);

    @Operation(summary = "Busca e detalha Curso por ID.")
    @ApiResponse(responseCode = "200", description = "Retorna Curso cadastrado.")
    public ResponseEntity<DadosDetalhamentoCurso> detalhar(@PathVariable Long id);

}
