import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class GarcomTest {
    Garcom garcom;
    Pedido pedido;
    ItemPedido pizza;
    ItemPedido refrigerante;

    @BeforeEach
    void setUp() {
        garcom = new Garcom();
        pedido = new Pedido(1);
        pizza = new ItemPedido("Pizza Margherita", 45.00, 1);
        refrigerante = new ItemPedido("Refrigerante", 8.00, 2);
    }

    @Test
    void deveAdicionarItemAoPedido() {
        Comando adicionarPizza = new AdicionarItemComando(pedido, pizza);
        garcom.executarComando(adicionarPizza);

        assertEquals(1, pedido.quantidadeItens());
        assertEquals("Pizza Margherita", pedido.getItens().get(0).getNome());
    }

    @Test
    void deveAdicionarMultiplosItensAoPedido() {
        Comando adicionarPizza = new AdicionarItemComando(pedido, pizza);
        Comando adicionarRefri = new AdicionarItemComando(pedido, refrigerante);

        garcom.executarComando(adicionarPizza);
        garcom.executarComando(adicionarRefri);

        assertEquals(2, pedido.quantidadeItens());
        assertEquals(61.00, pedido.calcularTotal(), 0.01);
    }

    @Test
    void deveRemoverItemDoPedido() {
        Comando adicionarPizza = new AdicionarItemComando(pedido, pizza);
        Comando adicionarRefri = new AdicionarItemComando(pedido, refrigerante);
        Comando removerPizza = new RemoverItemComando(pedido, pizza);

        garcom.executarComando(adicionarPizza);
        garcom.executarComando(adicionarRefri);
        garcom.executarComando(removerPizza);

        assertEquals(1, pedido.quantidadeItens());
        assertEquals("Refrigerante", pedido.getItens().get(0).getNome());
    }

    @Test
    void deveEnviarPedidoParaCozinha() {
        Comando adicionarPizza = new AdicionarItemComando(pedido, pizza);
        Comando enviarCozinha = new EnviarCozinhaComando(pedido);

        garcom.executarComando(adicionarPizza);
        garcom.executarComando(enviarCozinha);

        assertEquals("Enviado para cozinha", pedido.getSituacao());
    }

    @Test
    void deveCancelarAdicaoDeItem() {
        Comando adicionarPizza = new AdicionarItemComando(pedido, pizza);
        Comando adicionarRefri = new AdicionarItemComando(pedido, refrigerante);

        garcom.executarComando(adicionarPizza);
        garcom.executarComando(adicionarRefri);
        garcom.cancelarUltimoComando();

        assertEquals(1, pedido.quantidadeItens());
        assertEquals("Pizza Margherita", pedido.getItens().get(0).getNome());
    }

    @Test
    void deveCancelarRemocaoDeItem() {
        Comando adicionarPizza = new AdicionarItemComando(pedido, pizza);
        Comando removerPizza = new RemoverItemComando(pedido, pizza);

        garcom.executarComando(adicionarPizza);
        garcom.executarComando(removerPizza);
        garcom.cancelarUltimoComando();

        assertEquals(1, pedido.quantidadeItens());
        assertEquals("Pizza Margherita", pedido.getItens().get(0).getNome());
    }

    @Test
    void deveCancelarEnvioParaCozinha() {
        Comando adicionarPizza = new AdicionarItemComando(pedido, pizza);
        Comando enviarCozinha = new EnviarCozinhaComando(pedido);

        garcom.executarComando(adicionarPizza);
        garcom.executarComando(enviarCozinha);
        garcom.cancelarUltimoComando();

        assertEquals("Novo", pedido.getSituacao());
    }

    @Test
    void deveExecutarVariosComandosECancelarNaOrdem() {
        Comando adicionarPizza = new AdicionarItemComando(pedido, pizza);
        Comando adicionarRefri = new AdicionarItemComando(pedido, refrigerante);
        Comando enviarCozinha = new EnviarCozinhaComando(pedido);

        garcom.executarComando(adicionarPizza);
        garcom.executarComando(adicionarRefri);
        garcom.executarComando(enviarCozinha);

        assertEquals("Enviado para cozinha", pedido.getSituacao());
        assertEquals(2, pedido.quantidadeItens());

        garcom.cancelarUltimoComando(); // Cancela envio
        assertEquals("Novo", pedido.getSituacao());

        garcom.cancelarUltimoComando(); // Remove refrigerante
        assertEquals(1, pedido.quantidadeItens());

        garcom.cancelarUltimoComando(); // Remove pizza
        assertEquals(0, pedido.quantidadeItens());
    }

    @Test
    void deveCalcularTotalDoPedidoCorretamente() {
        Comando adicionarPizza = new AdicionarItemComando(pedido, pizza);
        Comando adicionarRefri = new AdicionarItemComando(pedido, refrigerante);

        garcom.executarComando(adicionarPizza);
        garcom.executarComando(adicionarRefri);

        // Pizza: 45.00 * 1 = 45.00
        // Refrigerante: 8.00 * 2 = 16.00
        // Total: 61.00
        assertEquals(61.00, pedido.calcularTotal(), 0.01);
    }
}