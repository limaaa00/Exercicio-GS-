package br.fiap.ExercicioGS.Service;

import br.fiap.ExercicioGS.DTO.ProdutoDTO;
import br.fiap.ExercicioGS.Entities.Produto;
import br.fiap.ExercicioGS.Exceptions.BusinessException;
import br.fiap.ExercicioGS.Repository.ProdutoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository repo;

    public ProdutoService(ProdutoRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public Produto create(ProdutoDTO dto) {
        repo.findByNome(dto.getNome()).ifPresent(p -> {
            throw new BusinessException("Produto já cadastrado");
        });

        Produto produto = Produto.builder()
                .nome(dto.getNome())
                .preco(dto.getPreco())
                .estoque(dto.getEstoque())
                .build();

        return repo.save(produto);
    }

    // ✅ Adicione este método
    @Transactional
    public Produto save(Produto produto) {
        return repo.save(produto);
    }

    public List<Produto> findAll() {
        return repo.findAll();
    }

    public Produto findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new BusinessException("Produto não encontrado: " + id));
    }
}

