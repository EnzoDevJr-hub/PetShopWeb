package br.com.petshop.servico;

import java.math.BigDecimal;

/** Catálogo de serviços: cada tipo carrega sua estratégia de preço (Strategy). */
public enum TipoServico {
    BANHO(new ServicoPorPorte("Banho", new BigDecimal("40"))),
    TOSA(new ServicoPorPorte("Tosa", new BigDecimal("60"))),
    CONSULTA(new ServicoPrecoFixo("Consulta", new BigDecimal("120")));

    private final Servico servico;

    TipoServico(Servico servico) { this.servico = servico; }

    public Servico servico() { return servico; }
}
