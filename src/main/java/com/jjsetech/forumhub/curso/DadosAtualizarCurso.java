package com.jjsetech.forumhub.curso;

import com.jjsetech.forumhub.domain.curso.CategoriaEnum;
import jakarta.validation.constraints.NotNull;

public record DadosAtualizarCurso (
        @NotNull
        Long id,
        String nome,
        CategoriaEnum categoriaEnum
){
}
