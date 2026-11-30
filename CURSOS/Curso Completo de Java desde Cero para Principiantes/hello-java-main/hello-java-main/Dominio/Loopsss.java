package Dominio;

import java.util.HashSet;

public class Loopsss {

    public static void main(String[] args) {

        //for

        for (int i = 0; i < 5 ; i++) {
            System.out.println("¡Hola, java!");
        }

        String[] names = {"Pepe", "Sanchez", "David"};


        for (int i = 0; i < names.length; i++){
            System.out.println(names[i]);
        }

        //forEach

        for (String name: names) {
            System.out.println(name);
        }

        HashSet<Integer> numeros = new HashSet<>();
        numeros.add(1);
        numeros.add(2);
        numeros.add(3);
        numeros.add(4);
        numeros.add(5);

        for (Integer numero: numeros) {
            System.out.println(numero);
        }

        int index = 0;

        while (index < 5) {

            System.out.println("Hello World!");
            index++;

        }

        do {
            System.out.println("Hola mundo");
    } while (1 == 2);









    }



}
