package br.fiap.ExercicioGS.Repository;

import br.fiap.ExercicioGS.Entities.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Optional<Cliente> findByNome(String email);

    Optional<Cliente> findByEmail(String email);
}
