package br.com.autoescola.repository;

import br.com.autoescola.model.entity.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AlunoRepository extends JpaRepository<Aluno, UUID> {
    boolean existsByEmail(String email);
    boolean existsByCpf(String cpf);
}
