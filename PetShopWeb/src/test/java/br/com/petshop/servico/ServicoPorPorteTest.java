package br.com.petshop.servico;

import static org.junit.jupiter.api.Assertions.assertEquals;

import br.com.petshop.model.Porte;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ServicoPorPorteTest {

    @ParameterizedTest
    @CsvSource({
        "PEQUENO, 40", "MEDIO, 52", "GRANDE, 64"
    })
    void banhoDeveCalcularPrecoPorPorte(Porte porte, String esperado) {
        Servico banho = new ServicoPorPorte("Banho", new BigDecimal("40"));
        assertEquals(0, new BigDecimal(esperado).compareTo(banho.calcularPreco(porte)));
    }

    @ParameterizedTest
    @CsvSource({
        "PEQUENO, 60", "MEDIO, 78", "GRANDE, 96"
    })
    void tosaDeveCalcularPrecoPorPorte(Porte porte, String esperado) {
        Servico tosa = new ServicoPorPorte("Tosa", new BigDecimal("60"));
        assertEquals(0, new BigDecimal(esperado).compareTo(tosa.calcularPreco(porte)));
    }
}
