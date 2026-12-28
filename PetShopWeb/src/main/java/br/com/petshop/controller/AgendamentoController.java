package br.com.petshop.controller;

import br.com.petshop.model.Agendamento;
import br.com.petshop.model.Porte;
import br.com.petshop.service.AgendaService;
import br.com.petshop.servico.TipoServico;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AgendamentoController {
    public record NovoAgendamento(Long petId, TipoServico servico, LocalDateTime dataHora) { }

    private final AgendaService agenda;

    public AgendamentoController(AgendaService agenda) { this.agenda = agenda; }

    @GetMapping("/agendamentos")
    public List<Agendamento> listar(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dia) {
        return agenda.agendaDoDia(dia);
    }

    @PostMapping("/agendamentos")
    @ResponseStatus(HttpStatus.CREATED)
    public Agendamento criar(@RequestBody NovoAgendamento dados) {
        return agenda.agendar(dados.petId(), dados.servico(), dados.dataHora());
    }

    @DeleteMapping("/agendamentos/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelar(@PathVariable Long id) { agenda.cancelar(id); }

    @GetMapping("/preco")
    public BigDecimal preco(@RequestParam TipoServico servico, @RequestParam Porte porte) {
        return servico.servico().calcularPreco(porte);
    }
}
