package br.com.unicesumar.prova.manager.vehicle.repositories;

import br.com.unicesumar.prova.manager.vehicle.entities.Acessorio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AcessorioRepository extends JpaRepository <Acessorio,Long> {
}
