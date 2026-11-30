package Dominio;

import java.util.Scanner;

public class EjerciciosCondicionales {


    public static void main(String[] args) {

        int edad = 0;
        Scanner scan = new Scanner(System.in);
        int numeroUno = 0;
        int numeroDos = 0;
        double nota = 0;


        System.out.println("Digite su edad");
        edad = scan.nextInt();

        if (edad < 18) {
            System.out.println("Es menor de edad, no puede votar");
        } else {
            System.out.println("Es mayor de edad, si puede votar");
        }

        System.out.println("Digita dos numeros");
        numeroUno = scan.nextInt();
        numeroDos = scan.nextInt();

        if (numeroUno > numeroDos) {
            System.out.println("numeroUno es mayor a numeroDos");
        } else if (numeroUno < numeroDos) {
            System.out.println("NumeroDos es mayor a numeroUno");
        } else {
            System.out.println("Son iguales");
        }

        if (numeroUno < 0) {
            System.out.println("El numero uno es negativo");
        } else if (numeroUno > 0) {
            System.out.println("El numero es positivo distinto a 0");
        } else {
            System.out.println("El numero es 0");
        }

        if ((numeroUno / 2) * 2 == numeroUno) {
            System.out.println("El numero es par");
        } else {
            System.out.println("El numero es impar");
        }

        if (numeroUno >= 0 && numeroUno <= 100) {
            System.out.println("Esta en el rango de 0 a 100");
        } else {
            System.out.println("Esta por fuera del rango de 0 a 100");
        }

        System.out.println("Digita tu nota (Para pasar necesitas un 3.0)");
        nota = scan.nextDouble();

        if (nota < 3) {
            System.out.println("Calificacion baja");
        } else if (nota < 4) {
            System.out.println("Tu nota es buena");
        } else {
            System.out.println("Tu nota es sobresaliente");
        }



    }







}
