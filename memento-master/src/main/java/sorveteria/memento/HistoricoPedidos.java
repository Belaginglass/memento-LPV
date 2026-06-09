package sorveteria.memento;

import java.util.ArrayList;
import java.util.List;

public class HistoricoPedidos {

    private List<PedidoMemento> estadosSalvos = new ArrayList<>();

    public void adicionar(PedidoMemento memento) {
        estadosSalvos.add(memento);
    }

    public PedidoMemento get(int indice) {
        return estadosSalvos.get(indice);
    }
}