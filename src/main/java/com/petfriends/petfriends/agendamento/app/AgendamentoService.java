package com.petfriends.petfriends.agendamento.app;

import com.petfriends.petfriends.agendamento.domain.Agendamento;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class AgendamentoService {

    private final ApplicationEventPublisher publisher;

    public AgendamentoService(ApplicationEventPublisher publisher) {
        this.publisher = publisher;
    }

    public Agendamento confirmar(Agendamento agendamento) {
        var event = agendamento.confirmar();
        publisher.publishEvent(event);
        return agendamento;
    }
}