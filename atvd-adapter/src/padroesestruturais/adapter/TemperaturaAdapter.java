package padroesestruturais.adapter;

public class TemperaturaAdapter extends TemperaturaFahrenheit {
    private ITemperatura temperaturaCelsius;

    public TemperaturaAdapter(ITemperatura temperaturaCelsius) {
        this.temperaturaCelsius = temperaturaCelsius;
    }

    public String recuperarTemperatura() {
        if (this.getFahrenheit() >= 100.0f)
            temperaturaCelsius.setTemperatura("Quente");
        else
        if (this.getFahrenheit() >= 70.0f)
            temperaturaCelsius.setTemperatura("Morno");
        else
        if (this.getFahrenheit() >= 50.0f)
            temperaturaCelsius.setTemperatura("Ameno");
        else
            temperaturaCelsius.setTemperatura("Frio");
        return temperaturaCelsius.getTemperatura();
    }

    public void salvarTemperatura() {
        if (temperaturaCelsius.getTemperatura().equals("Quente"))
            this.setFahrenheit(100.0f);
        else
        if (temperaturaCelsius.getTemperatura().equals("Morno"))
            this.setFahrenheit(70.0f);
        else
        if (temperaturaCelsius.getTemperatura().equals("Ameno"))
            this.setFahrenheit(50.0f);
        else
            this.setFahrenheit(0.0f);
    }
}