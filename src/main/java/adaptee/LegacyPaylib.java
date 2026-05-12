package adaptee;

public class LegacyPaylib {

    public void realizarTransaccion(int centavos, String codigoDivisa) {
        System.out.println("[LegacyPayLib] Transaccion completada: " + centavos + " centavos, divisa: " + codigoDivisa);
    }
}
