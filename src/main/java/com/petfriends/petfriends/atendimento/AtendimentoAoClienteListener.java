package com.petfriends.petfriends.atendimento;

import com.petfriends.petfriends.shared.domain.events.AgendamentoConfirmadoEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class AtendimentoAoClienteListener {

    @EventListener
    public void aoConfirmar(AgendamentoConfirmadoEvent event) {
    }
}