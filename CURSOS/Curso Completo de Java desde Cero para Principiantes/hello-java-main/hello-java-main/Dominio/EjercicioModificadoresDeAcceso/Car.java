package Dominio.EjercicioModificadoresDeAcceso;

public class Car {

    private int speed;

    public void acelerate(int amount) {

        if (speed + amount <= 120) {
            speed += amount;
        } else {
            speed = 120;
            System.out.println("Se alcanzo el limite de velocidad");
        }

    }

    public void brake(int amount) {

        if (speed - amount < 0) {
            speed -= amount;
        } else {
            speed = 0;
            System.out.println("Ya se freno el vehiculo, no se puede frenar mas");

        }



    }




}
