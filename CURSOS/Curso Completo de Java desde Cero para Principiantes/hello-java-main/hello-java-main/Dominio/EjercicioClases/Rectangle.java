package Dominio.EjercicioClases;

public class Rectangle {

    private int altura;
    private int ancho;

    public Rectangle (int altura, int ancho) {

        this.altura = altura;
        this.ancho = ancho;

    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public int getAltura() {
        return altura;
    }

    public int getAncho() {
        return ancho;
    }

    public void setAncho(int ancho) {
        this.ancho = ancho;
    }

    public int calcularParametro() {

        return (ancho * 2) + (altura * 2);
    }

    public int calcularArea () {
        return ancho * altura;
    }
}
