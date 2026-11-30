package Dominio.EjerciciosPolimorfismo;

public class Cow extends Animal{

    public void makeSound() {
        System.out.println("Muuuu Muuuu");
    }

    @Override
    public String type() {
        return "Vaca";
    }
}
