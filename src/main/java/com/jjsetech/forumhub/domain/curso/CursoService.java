package com.jjsetech.forumhub.domain.curso;

import com.jjsetech.forumhub.curso.DadosAtualizarCurso;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CursoService {

    @Autowired
    CursoRepository cursoRepository;

    public DadosDetalhamentoCurso salvar(@Valid DadosCadastroCurso dadoscadastroCurso) {
        var curso = cursoRepository.save(new Curso(dadoscadastroCurso));
        return new DadosDetalhamentoCurso(curso);
    }

    public Page<DadosDetalhamentoCurso> listartodos(Pageable pageable) {
        return cursoRepository.findAll(pageable).map(DadosDetalhamentoCurso::new);
    }

    public DadosDetalhamentoCurso atualizar(@Valid DadosAtualizarCurso dadosAtualizarCurso) {
        var cursoEncontrado = cursoRepository.getReferenceById(dadosAtualizarCurso.id());
        cursoEncontrado.atualizaDados(dadosAtualizarCurso);
        return new DadosDetalhamentoCurso(cursoEncontrado);
    }

    public DadosDetalhamentoCurso detalhar(Long id) {
        var cursoEncontrado = cursoRepository.findById(id);
        if(cursoEncontrado.isEmpty()) {
            throw new RuntimeException("Curso não encontrado");
        }
        return new DadosDetalhamentoCurso(cursoEncontrado.get());
    }
}
