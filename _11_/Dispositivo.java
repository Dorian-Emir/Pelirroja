package _11_;
//Dorian Emir Cardenas Vicente
//S24006903
//11/05/2026
public class Dispositivo {
    // Atributos privados para cumplir con el encapsulamiento [cite: 26, 42]
    private String nombre;
    private boolean encendido;
    private int id;

    // Constructor [cite: 13]
    public Dispositivo(String nombre, int id) {
        this.nombre = nombre;
        this.id = id;
        this.encendido = false; // Por defecto inicia apagado
    }

    // Métodos de comportamiento [cite: 30]
    public void encender() {
        this.encendido = true;
    }

    public void apagar() {
        this.encendido = false;
    }

    public void mostrarEstado() {
        String estado = encendido ? "Encendido" : "Apagado";
        System.out.println("ID: " + id + " | Dispositivo: " + nombre + " | Estado: " + estado);
    }

    // Getters y Setters [cite: 49, 50]
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public boolean isEncendido() { return encendido; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
}
