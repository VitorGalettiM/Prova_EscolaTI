package br.com.unicesumar.prova.manager.vehicle.services;

import br.com.unicesumar.prova.manager.vehicle.entities.Acessorio;
import br.com.unicesumar.prova.manager.vehicle.entities.Veiculo;
import br.com.unicesumar.prova.manager.vehicle.repositories.VeiculoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VeiculoService {

    private final VeiculoRepository repo;

    public VeiculoService(VeiculoRepository repo) {
        this.repo = repo;
    }

    @Transactional(readOnly = true)
    public List<Veiculo> listar() {
        return repo.findAll();
    }

    @Transactional(readOnly = true)
    public Veiculo obter(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Veículo não encontrado"));
    }

    @Transactional
    public Veiculo criar(Veiculo v) {
        return repo.save(v);
    }

    @Transactional
    public Veiculo atualizar(Long id, Veiculo dados) {
        Veiculo v = obter(id);
        v.setModelo(dados.getModelo());
        v.setAnoFabricacao(dados.getAnoFabricacao());
        v.setPlaca(dados.getPlaca());

        v.getAcessorios().clear();
        if (dados.getAcessorios() != null) {
            dados.getAcessorios().forEach(a -> v.addAcessorio(new Acessorio(a.getNome())));
        }
        return v;
    }

    @Transactional
    public void deletar(Long id) {
        repo.deleteById(id);
    }

    @Transactional
    public Veiculo adicionarAcessorio(Long idVeiculo, Acessorio acessorio) {
        Veiculo v = obter(idVeiculo);
        v.addAcessorio(acessorio);
        return v;
    }

    @Transactional
    public Veiculo removerAcessorio(Long idVeiculo, Long idAcessorio) {
        Veiculo v = obter(idVeiculo);
        v.getAcessorios().removeIf(a -> a.getId() != null && a.getId().equals(idAcessorio));
        return v;
    }
}