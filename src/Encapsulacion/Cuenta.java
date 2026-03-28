package Encapsulacion;

public class Cuenta {

	private String titular;
    private double saldo;

    public Cuenta(String titular, double saldoInicial) {
        this.titular = titular;
        if (saldoInicial >= 0) {
            this.saldo = saldoInicial;
        } else {
            this.saldo = 0;
            System.out.println("El saldo inicial no puede ser negativo. Se ha establecido en 0.");
        }
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depósito exitoso de: Q" + monto + ". Nuevo saldo: Q" + saldo);
        } else {
            System.out.println("El monto a depositar debe ser mayor a 0.");
        }
    }

    public void retirar(double monto) {
        if (monto > 0) {
            if (saldo >= monto) {
                saldo -= monto;
                System.out.println("Retiro exitoso de: Q" + monto + ". Nuevo saldo: Q" + saldo);
            } else {
                System.out.println("Fondos insuficientes para retirar Q" + monto + ". Saldo actual: Q" + saldo);
            }
        } else {
            System.out.println("El monto a retirar debe ser mayor a 0.");
        }
    }

    public void mostrarSaldo() {
        System.out.println("Titular: " + titular + " | Saldo actual: Q" + saldo);
    }
}
