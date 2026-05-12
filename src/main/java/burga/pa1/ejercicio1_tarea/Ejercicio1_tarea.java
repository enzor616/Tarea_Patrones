package burga.pa1.ejercicio1_tarea;

import adaptee.LegacyPaylib;
import adapter.LegacyPayAdapter;
import cliente.Tienda;
import target.PasarelaPago;

public class Ejercicio1_tarea {

    public static void main(String[] args) {
        // Crear la librería legacy
        LegacyPaylib legacyLib = new LegacyPaylib();

        // Crear el adaptador
        PasarelaPago adaptador = new LegacyPayAdapter(legacyLib);

        // Crear la tienda con el adaptador
        Tienda tienda = new Tienda(adaptador);

        // Realizar pagos de prueba 
        System.out.println("--- Pago 1 ---");
        tienda.realizarPago(150.75, "soles");

        System.out.println("\n--- Pago 2 ---");
        tienda.realizarPago(49.99, "PEN");

        System.out.println("\n--- Pago adicional (dolares) ---");
        tienda.realizarPago(75.50, "dolares");
    }
}
