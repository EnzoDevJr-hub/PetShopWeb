package br.com.petshop.model;

import jakarta.persistence.*;

@Entity
public class Pet {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    @Enumerated(EnumType.STRING)
    private Porte porte;
    @ManyToOne(optional = false)
    private Cliente dono;

    protected Pet() { }

    public Pet(String nome, Porte porte, Cliente dono) {
        this.nome = nome;
        this.porte = porte;
        this.dono = dono;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public Porte getPorte() { return porte; }
    public Cliente getDono() { return dono; }
}
