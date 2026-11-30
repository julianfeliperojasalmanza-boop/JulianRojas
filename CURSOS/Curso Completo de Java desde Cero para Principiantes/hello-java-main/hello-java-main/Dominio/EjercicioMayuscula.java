package Dominio;

import java.util.ArrayList;

public class EjercicioMayuscula {



    static void main(String[] args) {

        //variables

        String nombre = "Julian Felipe Rojas Almanza";
        ArrayList<Character> letras = new ArrayList<>();
        boolean mayuscula = false;


        //Operaciones

        for (int i = 0; i < nombre.length(); i++) {
            letras.add(i, nombre.charAt(i));

        }

        for (int i = 0; i < letras.size(); i++) {


            if (mayuscula) {
                letras.set(i, Character.toUpperCase(letras.get(i)));
                mayuscula = false;
            }

            if (letras.get(i) == ' ') {
                mayuscula = true;
            } else {
                mayuscula = false;
            }

        }


        for (int i = 0; i < letras.size(); i++) {
            System.out.print(letras.get(i));
        }

        System.out.println(letras.toString());


    }




}
