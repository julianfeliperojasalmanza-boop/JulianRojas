package Dominio.EjerciciosPolimorfismo;

public class Circle extends Shape{

    private int radio;

    public Circle(int radio) {
        this.radio = radio;
    }

    public void calculateArea() {
        System.out.println(Math.PI * Math.pow(radio, 2));
    }



}
