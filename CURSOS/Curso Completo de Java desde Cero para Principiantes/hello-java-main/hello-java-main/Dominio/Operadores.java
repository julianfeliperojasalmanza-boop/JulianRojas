package Dominio;

public class Operadores {


    public static void main(String[] args) {
        //Variable

        String name = "Julian Felipe Rojas Almanza";
        int edad = 19;

        //Arimetrico

        System.out.println("+, -, /, *");

        //Asignacion

        System.out.println("=, ejemplo: a = b * 2");

        //Comparacion

        System.out.println("a == b, a != b, <, >");

        //Logicos

        System.out.println("||, &&, ");

        //Unarios

        System.out.println("a++, b--");

        //concatenacion

        System.out.println("string + string");

        //Longitud

        String lenght = "longitud del string";

        //Coger un caracter del String;

        char charAt = lenght.charAt(0);
        System.out.println(charAt);

        //Substring

        System.out.println(name.substring(7, 13));

        //toUpperCase, toLowerCase

        System.out.println(name.toLowerCase());
        System.out.println(name.toUpperCase());

        System.out.println(name);

        //Contains

        String universidad = "Pontificia Universidad Javeriana";
        System.out.println(universidad.contains("Javeriana"));

        // Equals

        String universidad2 = "Los Andes";
        System.out.println(universidad.equals(universidad2));

        //Operaciones remplazo, eliminacion, etc.

        String presentacion = " Hola, me llamo Julian ";
        System.out.println(presentacion);
        System.out.println(presentacion.trim());
        System.out.println(presentacion.replace(" ","" ));

        //Format

        System.out.println(String.format("hola mi nombre es %s,tengo %d años", name, edad));








    }
}
