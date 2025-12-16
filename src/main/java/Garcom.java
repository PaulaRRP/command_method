import java.util.ArrayList;
import java.util.List;

public class Garcom {
    private List<Comando> comandos = new ArrayList<>();

    public void executarComando(Comando comando) {
        this.comandos.add(comando);
        comando.executar();
    }

    public void cancelarUltimoComando() {
        if (comandos.size() != 0) {
            Comando comando = this.comandos.get(this.comandos.size() - 1);
            comando.cancelar();
            this.comandos.remove(this.comandos.size() - 1);
        }
    }

    public int quantidadeComandos() {
        return comandos.size();
    }
}