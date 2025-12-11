package padroescomportamentais.command;

import java.util.ArrayList;
import java.util.List;

public class ControladorSmartHome {

    private List<Tarefa> tarefas = new ArrayList<Tarefa>();

    public void executarTarefa(Tarefa tarefa) {
        this.tarefas.add(tarefa);
        tarefa.executar();
    }

    public void cancelarUltimaTarefa() {
        if (!tarefas.isEmpty()) {
            Tarefa tarefa = tarefas.get(tarefas.size() - 1);
            tarefa.cancelar();
            tarefas.remove(tarefas.size() - 1);
        }
    }
}
