package cliente;

import target.PasarelaPago;

public class Tienda {
    private final PasarelaPago pasarelaPago;

    public Tienda(PasarelaPago pasarelaPago) {
        this.pasarelaPago = pasarelaPago;
    }

    public void realizarPago(double monto, String moneda) {
        System.out.println("[Tienda] Iniciando pago de " + monto + " " + moneda);
        pasarelaPago.procesarPago(monto, moneda);
    }
}