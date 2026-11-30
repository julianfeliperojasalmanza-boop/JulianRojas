package Dominio.EjerciciosHerencia;

public class Circle extends Shape {

    private double radio;

    @Override
    public void calculateArea() {

        System.out.println(Math.PI * Math.pow(radio, 2));
    }
}
