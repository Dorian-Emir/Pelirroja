package _11_;
//Dorian Emir Cardenas Vicente
//S24006903
//11/05/2026
public class SistemaIndustrial {
    public static void main(String[] args) {
        // Parte 6: Polimorfismo - Arreglo de tipo Dispositivo [cite: 65, 69, 87]
        Dispositivo[] dispositivos = new Dispositivo[4];

        dispositivos[0] = new MotorIndustrial("Motor de Banda", 101);
        dispositivos[1] = new SensorTemperatura("Sensor Caldera", 201);
        dispositivos[2] = new MotorIndustrial("Ventilador Principal", 102);
        dispositivos[3] = new SensorTemperatura("Sensor Ambiente", 202);

        // Operaciones y Casos de Prueba [cite: 83]
        System.out.println("--- INICIANDO PRUEBAS DE SISTEMA ---");

        // 1. Probar validaciones (Encapsulamiento) [cite: 81, 86, 88]
        ((MotorIndustrial) dispositivos[0]).setVelocidad(150); // Valor inválido
        ((MotorIndustrial) dispositivos[0]).setVelocidad(75);  // Valor válido
        
        ((SensorTemperatura) dispositivos[1]).setTemperatura(45.5);

        // 2. Encender dispositivos y mostrar estados [cite: 78, 80, 84, 85]
        for (Dispositivo d : dispositivos) {
            d.encender();
            d.mostrarEstado(); // Ejecuta el método sobrescrito de cada clase hija
        }
    }
}