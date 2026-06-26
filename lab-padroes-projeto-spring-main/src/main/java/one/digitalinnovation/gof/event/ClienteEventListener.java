package one.digitalinnovation.gof.event;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class ClienteEventListener {

    @EventListener
    public void onClienteEvent(ClienteEvent event) {
        String mensagem;
        switch (event.getTipo()) {
            case INSERIDO:
                mensagem = "Cliente inserido: " + event.getCliente().getNome();
                break;
            case ATUALIZADO:
                mensagem = "Cliente atualizado: id=" + event.getCliente().getId()
                        + ", nome=" + event.getCliente().getNome();
                break;
            case DELETADO:
                mensagem = "Cliente deletado: id=" + event.getCliente().getId();
                break;
            default:
                mensagem = "Evento desconhecido";
        }
        System.out.println("[OBSERVER] " + mensagem);
    }
}
