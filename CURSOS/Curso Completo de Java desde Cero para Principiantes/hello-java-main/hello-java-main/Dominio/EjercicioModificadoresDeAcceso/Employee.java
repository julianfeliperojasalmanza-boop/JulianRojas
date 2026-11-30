package Dominio.EjercicioModificadoresDeAcceso;

public class Employee {
    private double salary;

    public void raiseSalary(double amount) {
        if (amount > 0) {
            salary = salary + amount;
        }


    }


}
