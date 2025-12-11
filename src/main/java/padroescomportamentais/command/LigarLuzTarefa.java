package padroescomportamentais.command;

public class LigarLuzTarefa implements Tarefa {

    private Luz luz;

    public LigarLuzTarefa(Luz luz) {
        this.luz = luz;
    }

    public void executar() {
        this.luz.ligar();
    }

    public void cancelar() {
        this.luz.desligar();
    }
}
