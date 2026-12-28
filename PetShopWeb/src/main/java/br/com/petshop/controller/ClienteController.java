package br.com.petshop.controller;

import br.com.petshop.model.Cliente;
import br.com.petshop.service.CadastroService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    public record NovoCliente(String nome, String telefone) { }

    private final CadastroService cadastro;

    public ClienteController(CadastroService cadastro) { this.cadastro = cadastro; }

    @GetMapping
    public List<Cliente> listar() { return cadastro.listarClientes(); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Cliente criar(@RequestBody NovoCliente dados) {
        return cadastro.criarCliente(dados.nome(), dados.telefone());
    }
}
