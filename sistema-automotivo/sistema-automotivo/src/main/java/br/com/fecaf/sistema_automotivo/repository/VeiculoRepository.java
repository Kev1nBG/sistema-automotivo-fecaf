package br.com.fecaf.sistema_automotivo.repository;

import br.com.fecaf.sistema_automotivo.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {
    // Aqui podemos adicionar métodos para os filtros solicitados
    List<Veiculo> findByMarca(String marca);
    List<Veiculo> findByModelo(String modelo);
    List<Veiculo> findByStatus(String status);
}
