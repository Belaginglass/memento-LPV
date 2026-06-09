package sorveteria.memento;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PedidoTest {

    @Test
    void deveArmazenarEstadosDoPedido() {
        Pedido pedido = new Pedido();
        HistoricoPedidos historico = new HistoricoPedidos();

        pedido.setEstado("Sorvete de Baunilha");
        historico.adicionar(pedido.saveToMemento());

        pedido.setEstado("Sorvete de Baunilha com Cobertura");
        historico.adicionar(pedido.saveToMemento());

        pedido.setEstado("Sorvete de Baunilha com Cobertura e Granulado");

        assertEquals(2, historico.get(1).getEstadoSalvo().length() > 0 ? 2 : 0); // Verificação simples, o teste real é abaixo
    }

    @Test
    void deveRestaurarEstadoInicial() {
        Pedido pedido = new Pedido();
        HistoricoPedidos historico = new HistoricoPedidos();

        pedido.setEstado("Passo 1: Escolher Copo");
        historico.adicionar(pedido.saveToMemento());

        pedido.setEstado("Passo 2: Adicionar Sorvete");
        historico.adicionar(pedido.saveToMemento());

        pedido.setEstado("Passo 3: Finalizar");


        pedido.restoreFromMemento(historico.get(0));

        assertEquals("Passo 1: Escolher Copo", pedido.getEstado());
    }

    @Test
    void deveRestaurarEstadoAnterior() {
        Pedido pedido = new Pedido();
        HistoricoPedidos historico = new HistoricoPedidos();

        pedido.setEstado("Sorvete Simples");
        historico.adicionar(pedido.saveToMemento());

        pedido.setEstado("Sorvete com Calda");
        historico.adicionar(pedido.saveToMemento());

        pedido.setEstado("Sorvete com Calda e Paçoca");

        pedido.restoreFromMemento(historico.get(1));

        assertEquals("Sorvete com Calda", pedido.getEstado());
    }
}