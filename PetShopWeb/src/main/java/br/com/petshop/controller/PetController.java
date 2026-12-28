package br.com.petshop.controller;

import br.com.petshop.model.Pet;
import br.com.petshop.model.Porte;
import br.com.petshop.service.CadastroService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pets")
public class PetController {
    public record NovoPet(String nome, Porte porte, Long clienteId) { }

    private final CadastroService cadastro;

    public PetController(CadastroService cadastro) { this.cadastro = cadastro; }

    @GetMapping
    public List<Pet> listar() { return cadastro.listarPets(); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Pet criar(@RequestBody NovoPet dados) {
        return cadastro.criarPet(dados.nome(), dados.porte(), dados.clienteId());
    }
}
