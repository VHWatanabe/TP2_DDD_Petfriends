package com.petfriends.petfriends.shared.domain.events;

import java.time.Instant;

public interface DomainEvent {
    String aggregateId();
    String eventType();
    Instant occurredOn();
}