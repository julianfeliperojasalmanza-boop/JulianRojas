package Dominio.EjerciciosPolimorfismo;

public class Dog extends Animal {

    @Override
    public void makeSound() {
        System.out.println("Guaf guaf");
    }

    @Override
    public String type() {
        return "Perro";
    }
}
