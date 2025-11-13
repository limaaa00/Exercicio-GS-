package br.fiap.ExercicioGS.Controller;

import br.fiap.ExercicioGS.DTO.VendaCreateDTO;
import br.fiap.ExercicioGS.Entities.Venda;
import br.fiap.ExercicioGS.Service.VendaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class VendaController {

    private final VendaService service;

    public VendaController(VendaService service) {
        this.service = service;
    }

    @PostMapping("/venda")
    public ResponseEntity<Venda> createVenda(@Valid @RequestBody VendaCreateDTO dto) {
        return ResponseEntity.status(201).body(service.createVenda(dto));
    }
    @GetMapping("/venda")
    public ResponseEntity<List<Venda>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }
    @GetMapping("/cliente/{id}/venda")
    public ResponseEntity<List<Venda>> findByCliente(@PathVariable Long id) {
        return ResponseEntity.ok(service.findByClienteId(id));
    }
    @GetMapping("produto/{id}/venda")
    public ResponseEntity<List<Venda>> findByProduto(@PathVariable Long id) {
        return ResponseEntity.ok(service.findByProdutoId(id));
    }
}
