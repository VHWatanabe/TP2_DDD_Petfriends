package com.petfriends.petfriends.agendamento.domain;

import java.time.Instant;

public final class SlotDeAgenda {

    private final Instant inicio;
    private final Instant fim;

    public SlotDeAgenda(Instant inicio, Instant fim) {
        if (inicio == null || fim == null || !fim.isAfter(inicio)) {
            throw new IllegalArgumentException("Janela de tempo inválida.");
        }
        this.inicio = inicio;
        this.fim = fim;
    }

    public Instant inicio() { return inicio; }
    public Instant fim()    { return fim; }
}