package Dominio.EjerciciosAbstract;

public class Rectangle extends Shape{

    private double altura = 0;
    private double ancho = 0;

    public Rectangle(double altura, double ancho) {
        this.altura = altura;
        this.ancho = ancho;
    }

    @Override
    public double calculateArea() {
        return altura * ancho;
    }
}
