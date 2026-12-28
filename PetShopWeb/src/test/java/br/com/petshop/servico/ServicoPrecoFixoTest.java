package br.com.petshop.servico;

import static org.junit.jupiter.api.Assertions.assertEquals;

import br.com.petshop.model.Porte;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class ServicoPrecoFixoTest {

    @Test
    void consultaNaoDeveVariarComOPorte() {
        Servico consulta = new ServicoPrecoFixo("Consulta", new BigDecimal("120"));
        for (Porte porte : Porte.values()) {
            assertEquals(new BigDecimal("120"), consulta.calcularPreco(porte));
        }
    }
}
