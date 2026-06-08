package padroesestruturais.adapter;

public class Termometro {
    ITemperatura temperatura;
    TemperaturaAdapter persistencia;

    public Termometro() {
        temperatura = new TemperaturaCelsius();
        persistencia = new TemperaturaAdapter(temperatura);
    }

    public void setTemperatura(String celsius) {
        temperatura.setTemperatura(celsius);
        persistencia.salvarTemperatura();
    }

    public String getTemperatura() {
        return persistencia.recuperarTemperatura();
    }

    // Metodo apenas para mostrar que esta convertendo celsius para fahrenheit atraves do adaptador
    public float getFahrenheit() {
        return persistencia.getFahrenheit();
    }
}