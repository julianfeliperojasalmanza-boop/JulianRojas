package Dominio;

public class StringEjercicios {

    public void main(String[] args) {

        String presentacion = "Hola!, ";
        String nombre = "Julian Felipe";

        //Operaciones

        String juntas = presentacion + nombre;
        System.out.println(juntas);

        System.out.println(nombre.length());

        System.out.println("" + juntas.charAt(0) + juntas.charAt(juntas.length() - 1));


        System.out.println(nombre.toUpperCase());
        System.out.println(nombre.toLowerCase());




    }


}
