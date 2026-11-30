package Dominio;

import java.util.ArrayList;

public class Arrays {

    public static void main(String[] args) {


        int numeros[] = new int[5];
        ArrayList<Integer> enteros = new ArrayList<>();


        for (int i = 0; i < numeros.length; i++) {

            if (i == 0) {
                numeros[i] = 1;
            } else {
                numeros[i] = numeros[i - 1] * 10;
            }

            System.out.println(numeros[i]);

        }

        String[] nombres = new String[5];

        for (int i = 0; i < nombres.length; i++) {
            nombres[i] = "Pepe";
        }

        //eliminar nombre en indice y todo nombre posterir moverlo un indice antes

        nombres[2] = "";




    }
}
