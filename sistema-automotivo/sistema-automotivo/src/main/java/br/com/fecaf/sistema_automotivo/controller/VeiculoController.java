package br.com.fecaf.sistema_automotivo.controller;

import br.com.fecaf.sistema_automotivo.model.Veiculo;
import br.com.fecaf.sistema_automotivo.repository.VeiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/veiculos")
public class VeiculoController {

    @Autowired
    private VeiculoRepository repository;

    // 1. Cadastrar Veículo [cite: 38, 80]
    @PostMapping
    public Veiculo cadastrar(@RequestBody Veiculo veiculo) {
        return repository.save(veiculo);
    }

    // 2. Listar Todos os Veículos [cite: 42, 81]
    @GetMapping
    public List<Veiculo> listarTodos() {
        return repository.findAll();
    }

    // 3. Atualizar Informações [cite: 44, 82]
    @PutMapping("/{id}")
    public Veiculo atualizar(@PathVariable Long id, @RequestBody Veiculo detalhes) {
        return repository.findById(id).map(veiculo -> {
            veiculo.setPreco(detalhes.getPreco());
            veiculo.setQuilometragem(detalhes.getQuilometragem());
            veiculo.setStatus(detalhes.getStatus());
            return repository.save(veiculo);
        }).orElseThrow(() -> new RuntimeException("Veículo não encontrado"));
    }

    // 4. Remover Veículo [cite: 46, 82]
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}