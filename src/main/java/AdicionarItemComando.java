public class AdicionarItemComando implements Comando {
    private Pedido pedido;
    private ItemPedido item;

    public AdicionarItemComando(Pedido pedido, ItemPedido item) {
        this.pedido = pedido;
        this.item = item;
    }

    @Override
    public void executar() {
        pedido.adicionarItem(item);
    }

    @Override
    public void cancelar() {
        pedido.removerItem(item);
    }
}