package Dominio.EjerciciosAbstract;

public class Circle extends Shape{

    private double radio = 0;

    public Circle(double radio) {
        this.radio = radio;
    }

    @Override
    public double calculateArea() {
        return Math.PI * (Math.pow(radio, 2));
    }
}
