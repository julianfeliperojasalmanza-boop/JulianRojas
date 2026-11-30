package Dominio.EjercicioModificadoresDeAcceso;

public class BankAccount {

    private double balance;

    public void deposit(double amount) {
        balance = amount + balance;
    }

    public void withdraw(double amount) {
        balance = balance - amount;
    }

    public BankAccount(double balance) {
        this.balance = balance;
    }
}
