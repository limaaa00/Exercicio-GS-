package br.fiap.ExercicioGS.Repository;

import br.fiap.ExercicioGS.Entities.Venda;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VendaRepository extends JpaRepository<Venda, Long> {
    List<Venda> findByClienteId(Long clienteid);
    List<Venda> findByProdutoId(Long produtoid);
}
