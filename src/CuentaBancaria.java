import java.util.ArrayList;

public class CuentaBancaria {

    private String nombreCliente;
    private String numeroCuenta;
    private double saldo;
    private ArrayList<String> historial;

    public CuentaBancaria(String nombreCliente, String numeroCuenta, double saldoInicial) {
        this.nombreCliente = nombreCliente;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
        this.historial = new ArrayList<>();
        historial.add("Cuenta creada con saldo inicial: " + saldoInicial);
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public double consultarSaldo() {
        return saldo;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            historial.add("Depósito realizado: +" + monto);
        }
    }

    public boolean retirar(double monto) {
        if (monto <= 0 || monto > saldo) {
            return false;
        }

        saldo -= monto;
        historial.add("Retiro realizado: -" + monto);
        return true;
    }

    public boolean transferir(CuentaBancaria destino, double monto) {
        if (monto <= 0 || monto > saldo) {
            return false;
        }

        saldo -= monto;
        destino.saldo += monto;

        historial.add("Transferencia enviada a cuenta " + destino.numeroCuenta + ": -" + monto);
        destino.historial.add("Transferencia recibida de cuenta " + numeroCuenta + ": +" + monto);

        return true;
    }

    public String obtenerHistorial() {
        StringBuilder texto = new StringBuilder();

        for (String movimiento : historial) {
            texto.append("- ").append(movimiento).append("\n");
        }

        return texto.toString();
    }

    public String obtenerDatos() {
        return "Cliente: " + nombreCliente +
                "\nNúmero de cuenta: " + numeroCuenta +
                "\nSaldo: " + saldo;
    }
}