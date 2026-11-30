package Dominio.EjerciciosPolimorfismo;

public class Electronic extends Product{

    @Override
    public void getPrice() {
        System.out.println("Precio de electronico");
    }
}
