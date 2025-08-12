package com.jjsetech.forumhub.domain.curso;

import com.jjsetech.forumhub.curso.DadosAtualizarCurso;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.*;

@Entity(name = "Curso")
@Table(name = "cursos")
@Getter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
@ToString
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(name = "categoria")
    @Enumerated(value = EnumType.STRING)
    CategoriaEnum categoriaEnum;

    public Curso(@Valid DadosCadastroCurso dadoscadastroCurso) {
        this.nome = dadoscadastroCurso.nome();
        this.categoriaEnum = dadoscadastroCurso.categoria();
    }

    public void atualizaDados(@Valid DadosAtualizarCurso dadosAtualizarCurso) {
        if(dadosAtualizarCurso.nome() != null)
            this.nome  = dadosAtualizarCurso.nome();

        if (dadosAtualizarCurso.categoriaEnum() !=  null)
            this.categoriaEnum  =  dadosAtualizarCurso.categoriaEnum();
    }
}
