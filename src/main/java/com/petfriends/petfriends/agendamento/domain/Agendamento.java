package com.petfriends.petfriends.agendamento.domain;

import com.petfriends.petfriends.shared.domain.events.AgendamentoConfirmadoEvent;
import java.time.Instant;
import java.util.Objects;

public final class Agendamento {

    public enum Status { CRIADO, CONFIRMADO, FINALIZADO, CANCELADO }

    private final String id;
    private final String clienteId;
    private final String profissionalId;
    private final String pagamentoId;
    private final SlotDeAgenda slot;
    private Status status;

    public Agendamento(String id,
                       String clienteId,
                       String profissionalId,
                       String pagamentoId,
                       SlotDeAgenda slot) {
        this.id = Objects.requireNonNull(id);
        this.clienteId = Objects.requireNonNull(clienteId);
        this.profissionalId = Objects.requireNonNull(profissionalId);
        this.pagamentoId = Objects.requireNonNull(pagamentoId);
        this.slot = Objects.requireNonNull(slot);
        this.status = Status.CRIADO;
    }

    public String getId() { return id; }
    public Status getStatus() { return status; }
    public SlotDeAgenda getSlot() { return slot; }

    public void validarRemarcacao(Instant novoInicio, Instant novoFim) {
        if (novoInicio == null || novoFim == null || !novoFim.isAfter(novoInicio)) {
            throw new IllegalArgumentException("Janela de tempo inválida para remarcação.");
        }
    }

    public AgendamentoConfirmadoEvent confirmar() {
        if (status != Status.CRIADO) {
            throw new IllegalStateException("A confirmação só é permitida a partir do estado CRIADO.");
        }
        this.status = Status.CONFIRMADO;
        return new AgendamentoConfirmadoEvent(this.id);
    }
}