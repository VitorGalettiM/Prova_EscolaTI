package br.com.unicesumar.prova.manager.vehicle.controllers;

import br.com.unicesumar.prova.manager.vehicle.entities.Acessorio;
import br.com.unicesumar.prova.manager.vehicle.entities.Veiculo;
import br.com.unicesumar.prova.manager.vehicle.services.VeiculoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/veiculos")
public class VeiculoController {

    private final VeiculoService service;

    public VeiculoController(VeiculoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Veiculo> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Veiculo obter(@PathVariable Long id) {
        return service.obter(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Veiculo criar(@RequestBody Veiculo v) {
        return service.criar(v);
    }

    @PutMapping("/{id}")
    public Veiculo atualizar(@PathVariable Long id, @RequestBody Veiculo v) {
        return service.atualizar(id, v);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }

    @PostMapping("/{id}/acessorios")
    public Veiculo addAcessorio(@PathVariable Long id, @RequestBody Acessorio acessorio) {
        return service.adicionarAcessorio(id, acessorio);
    }

    @DeleteMapping("/{id}/acessorios/{idAcessorio}")
    public Veiculo removeAcessorio(@PathVariable Long id, @PathVariable Long idAcessorio) {
        return service.removerAcessorio(id, idAcessorio);
    }
}
