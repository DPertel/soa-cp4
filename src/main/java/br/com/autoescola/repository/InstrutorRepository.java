package br.com.autoescola.repository;

import br.com.autoescola.model.entity.Instrutor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface InstrutorRepository extends JpaRepository<Instrutor, UUID> {
    boolean existsByEmail(String email);
    boolean existsByCnh(String cnh);
}
