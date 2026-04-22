package main;

public class cuentabancaria {

    private double saldo;

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public cuentabancaria(double saldo) {
        this.saldo = saldo;
    }

    public void Depositar(double saldo) {
        if (saldo > 0) {
            saldo += saldo;
            System.out.println("Deposito exitoso");
        }
    }

    public void Retirar(double saldo) {
        if (saldo > 0 && saldo <= saldo) {
            saldo -= saldo;
            System.out.println("Retiro exitoso");
        } else {
            System.out.println("Fondos insuficientes o cantidad no valida");
        }
    }

}
