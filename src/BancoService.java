import javax.swing.JOptionPane;
import java.util.ArrayList;

public class BancoService {

    private ArrayList<CuentaBancaria> cuentas;

    public BancoService() {
        cuentas = new ArrayList<>();
    }

    public void iniciar() {
        int opcion = 0;

        do {
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog(
                        "===== MENÚ BANCO =====\n" +
                                "1. Crear cuenta\n" +
                                "2. Mostrar cuentas\n" +
                                "3. Depositar\n" +
                                "4. Retirar\n" +
                                "5. Consultar saldo\n" +
                                "6. Ver historial\n" +
                                "7. Transferir\n" +
                                "8. Salir\n\n" +
                                "Seleccione una opción:"
                ));

                switch (opcion) {
                    case 1:
                        crearCuenta();
                        break;
                    case 2:
                        mostrarCuentas();
                        break;
                    case 3:
                        depositar();
                        break;
                    case 4:
                        retirar();
                        break;
                    case 5:
                        consultarSaldo();
                        break;
                    case 6:
                        verHistorial();
                        break;
                    case 7:
                        transferir();
                        break;
                    case 8:
                        JOptionPane.showMessageDialog(null, "Saliendo del sistema...");
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opción inválida.");
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Debe ingresar un dato válido.");
            }

        } while (opcion != 8);
    }

    private void crearCuenta() {
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del cliente:");
        String numero = JOptionPane.showInputDialog("Ingrese el número de cuenta:");

        if (buscarCuenta(numero) != null) {
            JOptionPane.showMessageDialog(null, "Ya existe una cuenta con ese número.");
            return;
        }

        double saldo = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el saldo inicial:"));

        if (saldo < 0) {
            JOptionPane.showMessageDialog(null, "El saldo inicial no puede ser negativo.");
            return;
        }

        CuentaBancaria cuenta = new CuentaBancaria(nombre, numero, saldo);
        cuentas.add(cuenta);

        JOptionPane.showMessageDialog(null, "Cuenta creada correctamente.");
    }

    private void mostrarCuentas() {
        if (cuentas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay cuentas registradas.");
            return;
        }

        StringBuilder texto = new StringBuilder("===== CUENTAS REGISTRADAS =====\n\n");

        for (CuentaBancaria cuenta : cuentas) {
            texto.append(cuenta.obtenerDatos()).append("\n");
            texto.append("-------------------------\n");
        }

        JOptionPane.showMessageDialog(null, texto.toString());
    }

    private CuentaBancaria buscarCuenta(String numeroCuenta) {
        for (CuentaBancaria cuenta : cuentas) {
            if (cuenta.getNumeroCuenta().equals(numeroCuenta)) {
                return cuenta;
            }
        }

        return null;
    }

    private void depositar() {
        String numero = JOptionPane.showInputDialog("Ingrese el número de cuenta:");
        CuentaBancaria cuenta = buscarCuenta(numero);

        if (cuenta == null) {
            JOptionPane.showMessageDialog(null, "Cuenta no encontrada.");
            return;
        }

        double monto = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el monto a depositar:"));

        if (monto <= 0) {
            JOptionPane.showMessageDialog(null, "El monto debe ser mayor que cero.");
            return;
        }

        cuenta.depositar(monto);
        JOptionPane.showMessageDialog(null, "Depósito realizado correctamente.");
    }

    private void retirar() {
        String numero = JOptionPane.showInputDialog("Ingrese el número de cuenta:");
        CuentaBancaria cuenta = buscarCuenta(numero);

        if (cuenta == null) {
            JOptionPane.showMessageDialog(null, "Cuenta no encontrada.");
            return;
        }

        double monto = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el monto a retirar:"));

        if (cuenta.retirar(monto)) {
            JOptionPane.showMessageDialog(null, "Retiro realizado correctamente.");
        } else {
            JOptionPane.showMessageDialog(null, "Monto inválido o saldo insuficiente.");
        }
    }

    private void consultarSaldo() {
        String numero = JOptionPane.showInputDialog("Ingrese el número de cuenta:");
        CuentaBancaria cuenta = buscarCuenta(numero);

        if (cuenta == null) {
            JOptionPane.showMessageDialog(null, "Cuenta no encontrada.");
            return;
        }

        JOptionPane.showMessageDialog(null,
                "Cliente: " + cuenta.getNombreCliente() +
                        "\nSaldo actual: " + cuenta.consultarSaldo());
    }

    private void verHistorial() {
        String numero = JOptionPane.showInputDialog("Ingrese el número de cuenta:");
        CuentaBancaria cuenta = buscarCuenta(numero);

        if (cuenta == null) {
            JOptionPane.showMessageDialog(null, "Cuenta no encontrada.");
            return;
        }

        JOptionPane.showMessageDialog(null,
                "Historial de movimientos\n\n" +
                        cuenta.obtenerHistorial());
    }

    private void transferir() {
        String numeroOrigen = JOptionPane.showInputDialog("Ingrese la cuenta origen:");
        CuentaBancaria origen = buscarCuenta(numeroOrigen);

        if (origen == null) {
            JOptionPane.showMessageDialog(null, "Cuenta origen no encontrada.");
            return;
        }

        String numeroDestino = JOptionPane.showInputDialog("Ingrese la cuenta destino:");
        CuentaBancaria destino = buscarCuenta(numeroDestino);

        if (destino == null) {
            JOptionPane.showMessageDialog(null, "Cuenta destino no encontrada.");
            return;
        }

        if (origen == destino) {
            JOptionPane.showMessageDialog(null, "No puede transferir a la misma cuenta.");
            return;
        }

        double monto = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el monto a transferir:"));

        if (origen.transferir(destino, monto)) {
            JOptionPane.showMessageDialog(null, "Transferencia realizada correctamente.");
        } else {
            JOptionPane.showMessageDialog(null, "Monto inválido o saldo insuficiente.");
        }
    }
}