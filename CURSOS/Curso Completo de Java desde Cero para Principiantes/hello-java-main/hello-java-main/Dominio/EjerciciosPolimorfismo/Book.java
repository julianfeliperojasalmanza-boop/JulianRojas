package Dominio.EjerciciosPolimorfismo;

public class Book extends Product{

    @Override
    public void getPrice() {
        System.out.println("Precio de libro");
    }
}
