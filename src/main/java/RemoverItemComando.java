public class RemoverItemComando implements Comando {
    private Pedido pedido;
    private ItemPedido item;

    public RemoverItemComando(Pedido pedido, ItemPedido item) {
        this.pedido = pedido;
        this.item = item;
    }

    @Override
    public void executar() {
        pedido.removerItem(item);
    }

    @Override
    public void cancelar() {
        pedido.adicionarItem(item);
    }
}