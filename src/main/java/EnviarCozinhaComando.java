public class EnviarCozinhaComando implements Comando {
    private Pedido pedido;

    public EnviarCozinhaComando(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public void executar() {
        pedido.enviarParaCozinha();
    }

    @Override
    public void cancelar() {
        pedido.cancelarEnvio();
    }
}