package Dominio.EjerciciosPolimorfismo;

public class Rectangle extends Shape {

    private int altura;
    private int ancho;

    public Rectangle(int altura, int ancho) {
        this.altura = altura;
        this.ancho = ancho;
    }

    @Override
    public void calculateArea() {
        System.out.println(altura * ancho);
    }
}
