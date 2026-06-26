package one.digitalinnovation.gof.event;

import one.digitalinnovation.gof.model.Cliente;
import org.springframework.context.ApplicationEvent;

public class ClienteEvent extends ApplicationEvent {

    private final TipoEvento tipo;
    private final Cliente cliente;

    public ClienteEvent(Object source, TipoEvento tipo, Cliente cliente) {
        super(source);
        this.tipo = tipo;
        this.cliente = cliente;
    }

    public TipoEvento getTipo() {
        return tipo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public enum TipoEvento {
        INSERIDO, ATUALIZADO, DELETADO
    }
}
