package Dominio.EjerciciosHerencia;

public class Rectangle extends Shape{

    private int altura;
    private int ancho;


    @Override
    public void calculateArea() {
        System.out.println(altura * ancho);
    }
}
