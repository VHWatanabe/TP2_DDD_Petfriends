package com.petfriends.petfriends.shared.domain.events;

import java.time.Instant;
import java.util.Objects;

public final class AgendamentoConfirmadoEvent implements DomainEvent {

    private final String aggregateId;
    private final Instant occurredOn = Instant.now();

    public AgendamentoConfirmadoEvent(String aggregateId) {
        this.aggregateId = Objects.requireNonNull(aggregateId, "aggregateId é obrigatório");
    }

    @Override public String aggregateId() { return aggregateId; }
    @Override public String eventType()   { return "AgendamentoConfirmado"; }
    @Override public Instant occurredOn() { return occurredOn; }
}