package br.com.petshop.service;

import br.com.petshop.model.Agendamento;
import br.com.petshop.model.Pet;
import br.com.petshop.repository.AgendamentoRepository;
import br.com.petshop.repository.PetRepository;
import br.com.petshop.servico.TipoServico;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AgendaService {
    private final AgendamentoRepository agendamentos;
    private final PetRepository pets;

    public AgendaService(AgendamentoRepository agendamentos, PetRepository pets) {
        this.agendamentos = agendamentos;
        this.pets = pets;
    }

    @Transactional
    public Agendamento agendar(Long petId, TipoServico tipo, LocalDateTime dataHora) {
        if (petId == null || tipo == null || dataHora == null) {
            throw new IllegalArgumentException("Pet, serviço e data/hora são obrigatórios");
        }
        Pet pet = pets.findById(petId)
                .orElseThrow(() -> new NoSuchElementException("Pet não encontrado: " + petId));
        if (agendamentos.existsByDataHora(dataHora)) {
            throw new IllegalStateException("Horário já ocupado: " + dataHora);
        }
        return agendamentos.save(new Agendamento(pet, tipo, dataHora));
    }

    @Transactional
    public void cancelar(Long id) {
        if (!agendamentos.existsById(id)) {
            throw new NoSuchElementException("Agendamento não encontrado: " + id);
        }
        agendamentos.deleteById(id);
    }

    public List<Agendamento> agendaDoDia(LocalDate dia) {
        return agendamentos.findByDataHoraBetweenOrderByDataHora(
                dia.atStartOfDay(), dia.atTime(LocalTime.MAX));
    }
}
