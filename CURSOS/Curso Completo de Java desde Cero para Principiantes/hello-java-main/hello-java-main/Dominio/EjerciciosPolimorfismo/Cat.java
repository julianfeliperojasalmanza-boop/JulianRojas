package Dominio.EjerciciosPolimorfismo;

public class Cat extends Animal{

    @Override
    public void makeSound() {
        System.out.println("Mia Miau");
    }

    @Override
    public String type() {
        return "Gato";
    }


}
