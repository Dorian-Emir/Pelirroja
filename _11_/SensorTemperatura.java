package _11_;
//Dorian Emir Cardenas Vicente
//S24006903
//11/05/2026
public class SensorTemperatura extends Dispositivo {
    private double temperatura; // [cite: 45, 46]

    public SensorTemperatura(String nombre, int id) {
        super(nombre, id);
    }

    public void setTemperatura(double temperatura) {
        // Validación: No existe temperatura menor al cero absoluto
        if (temperatura >= -273.15) {
            this.temperatura = temperatura;
        } else {
            System.out.println("Error: Temperatura físicamente imposible.");
        }
    }

    public double getTemperatura() { return temperatura; }

    @Override
    public void mostrarEstado() {
        super.mostrarEstado();
        System.out.println(" -> Lectura: " + temperatura + "°C");
    }
}
