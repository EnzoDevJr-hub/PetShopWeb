package br.com.petshop.service;

import static org.junit.jupiter.api.Assertions.*;

import br.com.petshop.model.*;
import br.com.petshop.servico.TipoServico;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
class AgendaServiceTest {
    @Autowired AgendaService agenda;
    @Autowired CadastroService cadastro;
    private Pet rex;
    private final LocalDateTime dezHoras = LocalDateTime.of(2027, 1, 10, 10, 0);

    @BeforeEach
    void preparar() {
        Cliente ana = cadastro.criarCliente("Ana", "(13) 99999-0000");
        rex = cadastro.criarPet("Rex", Porte.GRANDE, ana.getId());
    }

    @Test
    void deveGravarValorConformeOPorte() {
        Agendamento a = agenda.agendar(rex.getId(), TipoServico.BANHO, dezHoras);
        assertEquals(0, new BigDecimal("64").compareTo(a.getValor()));
    }

    @Test
    void naoDevePermitirHorarioDuplicado() {
        agenda.agendar(rex.getId(), TipoServico.BANHO, dezHoras);
        assertThrows(IllegalStateException.class,
                () -> agenda.agendar(rex.getId(), TipoServico.TOSA, dezHoras));
    }

    @Test
    void deveListarAgendaOrdenadaPorHorario() {
        agenda.agendar(rex.getId(), TipoServico.BANHO, dezHoras);
        agenda.agendar(rex.getId(), TipoServico.TOSA, dezHoras.minusHours(2));
        assertEquals(dezHoras.minusHours(2), agenda.agendaDoDia(dezHoras.toLocalDate()).get(0).getDataHora());
    }

    @Test
    void cancelarDeveLiberarOHorario() {
        Agendamento a = agenda.agendar(rex.getId(), TipoServico.BANHO, dezHoras);
        agenda.cancelar(a.getId());
        agenda.agendar(rex.getId(), TipoServico.BANHO, dezHoras);
        assertEquals(1, agenda.agendaDoDia(dezHoras.toLocalDate()).size());
    }

    @Test
    void cancelarIdInexistenteDeveFalhar() {
        assertThrows(java.util.NoSuchElementException.class, () -> agenda.cancelar(999999L));
    }
}
