package br.com.petshop.service;

import br.com.petshop.model.Cliente;
import br.com.petshop.model.Pet;
import br.com.petshop.model.Porte;
import br.com.petshop.repository.ClienteRepository;
import br.com.petshop.repository.PetRepository;
import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;

@Service
public class CadastroService {
    private final ClienteRepository clientes;
    private final PetRepository pets;

    public CadastroService(ClienteRepository clientes, PetRepository pets) {
        this.clientes = clientes;
        this.pets = pets;
    }

    public Cliente criarCliente(String nome, String telefone) {
        return clientes.save(new Cliente(Validacao.nome(nome, "Nome"), Validacao.telefone(telefone)));
    }

    public Pet criarPet(String nome, Porte porte, Long clienteId) {
        if (porte == null || clienteId == null) {
            throw new IllegalArgumentException("Porte e dono são obrigatórios");
        }
        Cliente dono = clientes.findById(clienteId)
                .orElseThrow(() -> new NoSuchElementException("Cliente não encontrado: " + clienteId));
        return pets.save(new Pet(Validacao.nome(nome, "Nome do pet"), porte, dono));
    }

    public List<Cliente> listarClientes() { return clientes.findAll(); }

    public List<Pet> listarPets() { return pets.findAll(); }
}
