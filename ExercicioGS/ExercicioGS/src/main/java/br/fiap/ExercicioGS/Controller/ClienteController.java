package br.fiap.ExercicioGS.Controller;

import br.fiap.ExercicioGS.DTO.ClienteDTO;
import br.fiap.ExercicioGS.Entities.Cliente;
import br.fiap.ExercicioGS.Service.ClienteService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> findAll() {
        return ResponseEntity.ok(clienteService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> findById(@PathVariable Long id) {
        Cliente cliente = clienteService.findById(id);
        return ResponseEntity.ok(cliente);
    }

    @PostMapping
    public ResponseEntity<Cliente> create(@RequestBody ClienteDTO dto) {
        Cliente novo = clienteService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }
}

