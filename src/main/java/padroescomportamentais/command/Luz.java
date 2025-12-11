package padroescomportamentais.command;

public class Luz {

    private String local;
    private String estado;

    public Luz(String local) {
        this.local = local;
    }

    public String getEstado() {
        return estado;
    }

    public void ligar() {
        this.estado = "Luz ligada";
    }

    public void desligar() {
        this.estado = "Luz desligada";
    }
}
