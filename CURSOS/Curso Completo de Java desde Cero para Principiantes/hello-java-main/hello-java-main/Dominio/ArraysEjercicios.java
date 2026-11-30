package Dominio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class ArraysEjercicios {

    public static void main(String[] args) {

        String[] arrayCinco = new String[5];

        System.out.println(arrayCinco.length);

        for (int i = 0; i < arrayCinco.length; i++) {
            arrayCinco[i] = "Pepe";
        }

        arrayCinco[2] = "Sanchez";

        for (int i = 0; i < arrayCinco.length; i++) {
            System.out.print(arrayCinco[i] + ", ");
        }

        ArrayList<Double> dobles = new ArrayList<>();


        int a = 1;

        System.out.println();
        for (int i = 0; i != 4; i++) {

            dobles.add(Math.pow(2,i));
            System.out.print(dobles.get(i) + " | ");
        }

        dobles.removeFirst();
        System.out.println();
        for (int i = 0; i < dobles.size(); i ++) {
            System.out.print(dobles.get(i) + " | ");
        }

        HashSet<String> nombres = new HashSet<>();
        nombres.add("Sofia");
        nombres.add("David");
        System.out.println();
        System.out.println(nombres);
        nombres.remove("Sofia");
        System.out.println(nombres);


        HashMap<Integer, String> hashNombres = new HashMap<>();
        hashNombres.put(3172148, "Julian");
        hashNombres.put(3167969, "Mama");

        hashNombres.replace(3172148, "Carlos");
        hashNombres.remove(3167969);

        System.out.println(hashNombres);





    }
}
