package Dominio;

public class Condicionales {

    public static void main(String[] args) {

        //variables

        int age = 22;
        int day = 6;

        //if

        if (age > 18) {
            System.out.println("Es mayor de edad");
        } else if (age == 18){
            System.out.println("Justo tiene 18 años");
        } else {
            System.out.println("Es menor de edad");
        }

        //Switch

        switch (day) {
            case 1:
                System.out.println("Hoy es lunes");
                break;
            case 2:
                System.out.println("Hoy es martes");
                break;
            case 3:
                System.out.println("Hoy es miercoles");
                break;
            default:
                System.out.println("No es ningun dia de los anteriores");
        }






    }
}
