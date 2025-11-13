package br.fiap.ExercicioGS.Service;

import br.fiap.ExercicioGS.DTO.VendaCreateDTO;
import br.fiap.ExercicioGS.Entities.Cliente;
import br.fiap.ExercicioGS.Entities.Produto;
import br.fiap.ExercicioGS.Entities.Venda;
import br.fiap.ExercicioGS.Exceptions.BusinessException;
import br.fiap.ExercicioGS.Repository.VendaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class VendaService {
    private final VendaRepository vendaRepo;
    private final ClienteService clienteService;
    private final ProdutoService produtoService;

    public VendaService(VendaRepository vendaRepo, ClienteService clienteService, ProdutoService produtoService) {
        this.vendaRepo = vendaRepo;
        this.clienteService = clienteService;
        this.produtoService = produtoService;
    }

    @Transactional
    public Venda createVenda(VendaCreateDTO dto){
        Cliente cliente = clienteService.findById(dto.getClienteId());
        Produto produto = produtoService.findById(dto.getProdutoId());

        if (produto.getEstoque() < dto.getQuantidade()) {
            throw new BusinessException("Estoque insuficiente para o produto: " + produto.getNome());
        }

        BigDecimal precoUnitario = produto.getPreco();
        BigDecimal total = precoUnitario.multiply(BigDecimal.valueOf(dto.getQuantidade()));

        Venda venda = Venda.builder()
                .cliente(cliente)
                .produto(produto)
                .quantidade(dto.getQuantidade())
                .precoUnitario(precoUnitario)
                .total(total)
                .dataVenda(LocalDateTime.now())
                .build();

        produto.setEstoque(produto.getEstoque() - dto.getQuantidade());
        produtoService.save(produto);

        return vendaRepo.save(venda);
    }
    public List<Venda> findAll(){
        return vendaRepo.findAll();
    }
    public List<Venda> findByClienteId(Long clienteId){
        return vendaRepo.findByClienteId(clienteId);
    }
    public List<Venda> findByProdutoId(Long produtoId){
        return vendaRepo.findByProdutoId(produtoId);
    }

}
