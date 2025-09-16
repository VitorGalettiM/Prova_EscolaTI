package br.com.unicesumar.prova.manager.vehicle.repositories;

import br.com.unicesumar.prova.manager.vehicle.entities.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {
}

