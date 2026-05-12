package adapter;

import adaptee.LegacyPaylib;
import target.PasarelaPago;

public class LegacyPayAdapter implements PasarelaPago {
    private final LegacyPaylib legacyPayLib;

    public LegacyPayAdapter(LegacyPaylib legacyPayLib) {
        this.legacyPayLib = legacyPayLib;
    }

    @Override
    public void procesarPago(double monto, String moneda) {
        // Convertir soles a centavos
        int centavos = (int) Math.round(monto * 100);
        
        // Convertir código de moneda
        String codigoDivisa;
        if (moneda.equalsIgnoreCase("soles") || moneda.equalsIgnoreCase("PEN")) {
            codigoDivisa = "PEN";
        } else if (moneda.equalsIgnoreCase("dolares") || moneda.equalsIgnoreCase("USD")) {
            codigoDivisa = "USD";
        } else {
            codigoDivisa = moneda;
        }
        
        System.out.println("[Adapter] Conversion: " + monto + " " + moneda + 
                           " → " + centavos + " centavos, divisa: " + codigoDivisa);
        
        legacyPayLib.realizarTransaccion(centavos, codigoDivisa);
    }
}