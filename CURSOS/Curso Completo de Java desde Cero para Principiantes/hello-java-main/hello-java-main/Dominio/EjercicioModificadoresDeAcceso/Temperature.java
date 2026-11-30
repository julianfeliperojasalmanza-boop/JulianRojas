package Dominio.EjercicioModificadoresDeAcceso;

public class Temperature {

    private double celsius;

    public void setCelsius(double celsius) {

        if (celsius < -100 || celsius > 100) {
            System.out.println("Temperatura invalida");
        } else {
            this.celsius = celsius;
        }
    }



}
