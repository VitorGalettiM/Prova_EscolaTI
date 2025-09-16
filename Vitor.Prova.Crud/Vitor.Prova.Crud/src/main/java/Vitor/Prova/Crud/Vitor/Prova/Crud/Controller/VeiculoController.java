package Vitor.Prova.Crud.Vitor.Prova.Crud.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/veiculo")
public class VeiculoController {

    private String modelo;
    private String placa;

}
