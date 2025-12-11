package padroescomportamentais.command;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ControladorSmartHomeTest {

    ControladorSmartHome controlador;
    Luz luz;

    @BeforeEach
    void setUp() {
        controlador = new ControladorSmartHome();
        luz = new Luz("Sala");
    }

    @Test
    void deveLigarLuz() {
        Tarefa ligarLuz = new LigarLuzTarefa(luz);
        controlador.executarTarefa(ligarLuz);

        assertEquals("Luz ligada", luz.getEstado());
    }

    @Test
    void deveDesligarLuz() {
        Tarefa desligarLuz = new DesligarLuzTarefa(luz);
        controlador.executarTarefa(desligarLuz);

        assertEquals("Luz desligada", luz.getEstado());
    }

    @Test
    void deveCancelarDesligarLuz() {
        Tarefa ligarLuz = new LigarLuzTarefa(luz);
        Tarefa desligarLuz = new DesligarLuzTarefa(luz);

        controlador.executarTarefa(ligarLuz);
        controlador.executarTarefa(desligarLuz);

        controlador.cancelarUltimaTarefa();

        assertEquals("Luz ligada", luz.getEstado());
    }
}
