package Dominio.EjercicioModificadoresDeAcceso;

public class Producto {

    // 2. Crea una clase Product con el atributo privado price. Añade el método setPrice(double price) que solo permita precios mayores a 0.

    private double price;

    public void setPrice(double price) {

        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Precio invalido, no se hizo nada.");
        }
    }

}
