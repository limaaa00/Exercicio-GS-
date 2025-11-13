package br.fiap.ExercicioGS.Service;


import br.fiap.ExercicioGS.DTO.ClienteDTO;
import br.fiap.ExercicioGS.Entities.Cliente;
import br.fiap.ExercicioGS.Exceptions.BusinessException;
import br.fiap.ExercicioGS.Repository.ClienteRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repo;

    public ClienteService(ClienteRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public Cliente create(ClienteDTO dto) {
        repo.findByEmail(dto.getEmail()).ifPresent(c -> {
            throw new BusinessException("Email já cadastrado");
        });

        Cliente cliente = Cliente.builder()
                .nome(dto.getNome())
                .email(dto.getEmail())
                .telefone(dto.getTelefone())
                .build();

        return repo.save(cliente);
    }

    public List<Cliente> findAll() {
        return repo.findAll();
    }
    public Cliente findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new BusinessException("Cliente não encontrado: " + id));
    }
}
