package br.com.petshop.model;

import br.com.petshop.servico.TipoServico;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Agendamento {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private Pet pet;
    @Enumerated(EnumType.STRING)
    private TipoServico tipo;
    @Column(name = "data_hora", unique = true)
    private LocalDateTime dataHora;
    private BigDecimal valor;

    protected Agendamento() { }

    public Agendamento(Pet pet, TipoServico tipo, LocalDateTime dataHora) {
        this.pet = pet;
        this.tipo = tipo;
        this.dataHora = dataHora;
        this.valor = tipo.servico().calcularPreco(pet.getPorte());
    }

    public Long getId() { return id; }
    public Pet getPet() { return pet; }
    public TipoServico getTipo() { return tipo; }
    public LocalDateTime getDataHora() { return dataHora; }
    public BigDecimal getValor() { return valor; }
}
