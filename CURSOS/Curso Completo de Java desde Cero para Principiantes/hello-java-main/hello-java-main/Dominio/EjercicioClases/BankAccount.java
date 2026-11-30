package Dominio.EjercicioClases;

public class BankAccount {

    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void saldo () {
        System.out.println("El saldo actual es de: " + balance);
    }

}
