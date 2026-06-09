package sorveteria.memento;

public class PedidoMemento {

    private String estado;

    public PedidoMemento(String estado) {
        this.estado = estado;
    }

    public String getEstadoSalvo() {
        return estado;
    }
}