import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int numero;
    private List<ItemPedido> itens = new ArrayList<>();
    private String situacao;

    public Pedido(int numero) {
        this.numero = numero;
        this.situacao = "Novo";
    }

    public int getNumero() {
        return numero;
    }

    public List<ItemPedido> getItens() {
        return itens;
    }

    public String getSituacao() {
        return situacao;
    }

    public void adicionarItem(ItemPedido item) {
        this.itens.add(item);
    }

    public void removerItem(ItemPedido item) {
        this.itens.remove(item);
    }

    public void enviarParaCozinha() {
        this.situacao = "Enviado para cozinha";
    }

    public void cancelarEnvio() {
        this.situacao = "Novo";
    }

    public double calcularTotal() {
        return itens.stream()
                .mapToDouble(item -> item.getPreco() * item.getQuantidade())
                .sum();
    }

    public int quantidadeItens() {
        return itens.size();
    }
}