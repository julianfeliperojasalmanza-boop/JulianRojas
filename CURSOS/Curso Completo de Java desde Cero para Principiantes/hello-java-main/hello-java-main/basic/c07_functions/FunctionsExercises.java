package basic.c07_functions;

/*
Clase 55 - Ejercicios: Funciones
Vídeo: https://youtu.be/JOAqpdM36wI?t=19521
*/

import java.util.ArrayList;
import java.util.Scanner;

public class FunctionsExercises {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int numero = 0;
        String nombre = "";
        int numeroUno = 0;
        int numeroDos = 0;

        ArrayList<Integer> enteros = new ArrayList<>();
        ArrayList<String> cadenas = new ArrayList<>();



        enteros.add(2);
        enteros.add(4);
        enteros.add(2);
        enteros.add(4);

        cadenas.add("Pepe");
        cadenas.add("Sanchez");
        cadenas.add("David");



        // 1. Crea una función que imprima "¡Te doy la bienvenida al curso de Java desde cero!".

        saludo();

        // 2. Escribe una función que reciba un nombre como parámetro y salude a esa persona.

        System.out.println("Cual es tu nombre");
        nombre = scan.nextLine();
        recebimiento(nombre);

        // 3. Haz un método que reciba dos números enteros y devuelva su resta.

        System.out.println("Digita dos numeros para restarlos");
        numeroUno = scan.nextInt();
        numeroDos = scan.nextInt();
        System.out.println(resta(numeroUno, numeroDos));


        // 4. Crea un método que calcule el cuadrado de un número (n * n).

        System.out.println("Digita un numero para recibir el cuadrado");
        numero = scan.nextInt();
        System.out.println(calcularCuadrado(numero));


        // 5. Escribe una función que reciba un número y diga si es par o impar.

        System.out.println("Digita un numero pa saber si es par o impar");

        numero = scan.nextInt();
        parOImpar(numero);


        // 6. Crea un método que reciba una edad y retorne true si es mayor de edad (y false en caso contrario).

        System.out.println("Digita una edad");
        numero = scan.nextInt();
        scan.nextLine();
        System.out.println(mayorDeEdad(numero));

        // 7. Implementa una función que reciba una cadena y retorne su longitud.

        System.out.println("Escribe una cadena para conocer su longitud");
        nombre = scan.nextLine();
        System.out.println(calcularLongitud(nombre));

        //  8. Crea un método que reciba un array de enteros, calcula su media y lo retorna.

        System.out.println(calcularMedia(enteros));

        // 9. Escribe un método que reciba un número y retorna su factorial.

        System.out.println("Escribe el numero para conocer su factorial: ");
        numero = scan.nextInt();
        System.out.println(factorial(numero));

        // 10. Crea una función que reciba un ArrayList<String> y lo recorra mostrando cada elemento.

        mostrarElementos(cadenas);

    }

    public static void saludo () {
        System.out.println("Te doy la bienvenida al curso de de java desde cero!");
    }

    public static void recebimiento (String nombre) {
        System.out.println("Bienvenido " + nombre);
    }

    public static int resta (int numeroUno, int numeroDos) {
        System.out.println("Resta");
        int resultado = numeroUno - numeroDos;
        return resultado;
    }

    public static int calcularCuadrado (int numero) {
        return numero *= numero;
    }

    public static void parOImpar (int numero) {
        System.out.println("Par o impar?");
        if (numero % 2 == 0) {
            System.out.println("Par");
        } else {
            System.out.println("impar");
        }

    }

    public static boolean mayorDeEdad (int edad) {

        if (edad < 18) {
            return false;
        } else {
            return true;
        }

    }

    public static int calcularLongitud (String cadena) {
        return cadena.length();
    }

    public static double calcularMedia (ArrayList<Integer> enteros) {

        int total = 0;


        for (int i = 0; i < enteros.size(); i++) {
            total += enteros.get(i);
        }


        return total/ enteros.size();


    }

    public static int factorial (int numero) {

        int factorial = 1;

        while (numero != 1) {
            factorial *= numero;
            numero -= 1;
        }

        return factorial;

    };

    public static void mostrarElementos (ArrayList<String> elementos) {


        for (int i = 0; i < elementos.size(); i++) {
            System.out.println(elementos.get(i));
        }
    };





}
