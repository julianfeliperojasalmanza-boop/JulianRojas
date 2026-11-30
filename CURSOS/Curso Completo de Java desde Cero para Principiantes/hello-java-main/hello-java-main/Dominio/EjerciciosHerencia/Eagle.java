package Dominio.EjerciciosHerencia;

public class Eagle extends Bird {


    @Override
    public void fly() {
        System.out.println("Volando firme");
        super.fly();
    }
}
