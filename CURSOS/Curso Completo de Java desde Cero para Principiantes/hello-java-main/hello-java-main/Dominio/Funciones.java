package Dominio;

import java.util.Scanner;

public class Funciones {

    public static void main(String[] args) {

        String nombre = "";
        String email = "";

        Scanner scan = new Scanner(System.in);

        System.out.println("Cual es tu email?");
        nombre = scan.nextLine();
        email = scan.nextLine();
        scan.nextLine();

        sendEmail(email, nombre);














    }

    public static void sendEmail (String email, String name) {
        System.out.println("Se envia " + email + " a " + name);

    }

}
