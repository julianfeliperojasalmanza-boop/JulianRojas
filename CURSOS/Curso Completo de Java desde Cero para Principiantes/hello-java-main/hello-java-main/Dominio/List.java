package Dominio;

import java.util.ArrayList;

public class List {

    public static void main(String[] args) {

        ArrayList<String> nombres = new ArrayList<>();



        nombres.add("Fernando");
        nombres.add("Camilo");
        nombres.add("Julian");

        System.out.println(nombres);

        nombres.removeFirst();

        System.out.println(nombres);

        System.out.println(nombres.getFirst());






    }



}
