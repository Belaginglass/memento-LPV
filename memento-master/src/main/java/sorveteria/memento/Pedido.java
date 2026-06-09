package sorveteria.memento;

public class Pedido {

    private String estado;

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getEstado() {
        return estado;
    }

    public PedidoMemento saveToMemento() {
        return new PedidoMemento(estado);
    }

    public void restoreFromMemento(PedidoMemento memento) {
        this.estado = memento.getEstadoSalvo();
    }
}