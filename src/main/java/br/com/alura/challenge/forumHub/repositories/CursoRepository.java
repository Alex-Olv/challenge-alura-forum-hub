package br.com.alura.challenge.forumHub.repositories;

import br.com.alura.challenge.forumHub.domain.curso.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}
