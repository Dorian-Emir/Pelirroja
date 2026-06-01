package _11_;
//Dorian Emir Cardenas Vicente
//S24006903
//11/05/2026
public class MotorIndustrial extends Dispositivo {
    private int velocidad; // Atributo específico [cite: 47, 48]

    public MotorIndustrial(String nombre, int id) {
        super(nombre, id);
        this.velocidad = 0;
    }

    // Setter con validación obligatoria [cite: 53, 55, 58]
    public void setVelocidad(int velocidad) {
        if (velocidad >= 0 && velocidad <= 100) {
            this.velocidad = velocidad;
        } else {
            System.out.println("Error: Velocidad " + velocidad + " inválida (Rango 0-100).");
        }
    }

    public int getVelocidad() { return velocidad; }

    @Override // Sobrescritura de método [cite: 61, 62, 63]
    public void mostrarEstado() {
        super.mostrarEstado();
        System.out.println(" -> Velocidad actual: " + velocidad + " RPM");
    }
}