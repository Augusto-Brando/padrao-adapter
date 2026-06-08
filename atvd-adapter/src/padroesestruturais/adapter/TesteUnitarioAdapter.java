package padroesestruturais.adapter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TesteUnitarioAdapter {

    @Test
    public void testTemperaturaQuente() {
        Termometro termometro = new Termometro();
        termometro.setTemperatura("Quente");
        assertEquals(100.0f, termometro.getFahrenheit());
    }

    @Test
    public void testTemperaturaMorno() {
        Termometro termometro = new Termometro();
        termometro.setTemperatura("Morno");
        assertEquals(70.0f, termometro.getFahrenheit());
    }

    @Test
    public void testTemperaturaAmeno() {
        Termometro termometro = new Termometro();
        termometro.setTemperatura("Ameno");
        assertEquals(50.0f, termometro.getFahrenheit());
    }

    @Test
    public void testTemperaturaFrio() {
        Termometro termometro = new Termometro();
        termometro.setTemperatura("Frio");
        assertEquals(0.0f, termometro.getFahrenheit());
    }

    @Test
    public void testRecuperarTemperaturaQuente() {
        Termometro termometro = new Termometro();
        termometro.setTemperatura("Quente");
        assertEquals("Quente", termometro.getTemperatura());
    }

    @Test
    public void testRecuperarTemperaturaMorno() {
        Termometro termometro = new Termometro();
        termometro.setTemperatura("Morno");
        assertEquals("Morno", termometro.getTemperatura());
    }

    @Test
    public void testConversaoBidirecional() {
        Termometro termometro = new Termometro();
        termometro.setTemperatura("Ameno");
        // celsius -> fahrenheit -> celsius
        assertEquals(50.0f, termometro.getFahrenheit());
        assertEquals("Ameno", termometro.getTemperatura());
    }
}