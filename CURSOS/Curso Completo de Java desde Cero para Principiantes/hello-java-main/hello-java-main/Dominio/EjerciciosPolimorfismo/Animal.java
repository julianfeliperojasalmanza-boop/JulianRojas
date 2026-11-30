package Dominio.EjerciciosPolimorfismo;

public class Animal {

    public void makeSound() {
        System.out.println("Hacer sonido");
    }

    public String type() {
        return "animal generico";
    }

    public void showAnimalType(Animal animal) {
        System.out.println(animal.type());
    }

}
