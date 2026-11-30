package basic.c08_oop;

/*
Clase 58 - Ejercicios: Clases y objetos
Vídeo: https://youtu.be/JOAqpdM36wI?t=21434
*/

import Dominio.EjercicioClases.*;
import Dominio.Persona;

import java.util.ArrayList;

public class ClassesExercises {

    public static void main(String[] args) {

        // 1. Crea una clase Book con atributos title y author. Crea un objeto y muestra sus datos.

        var libro = new Book("Julian", "Necesidad");
        libro.presentarse();

        // 2. Crea una clase Dog con un método bark() que imprima su sonido.

        var perro = new Dog("Soko", "Miau");
        perro.bark();

        // 3. Añade un constructor a la clase Book que reciba title y author.

        //Hecho

        // 4. Crea una clase Car con atributos brand y model y un método showData().

        var carro = new Car("Toyota", "Sedanes");
        carro.showData();

        // 5. Crea una clase Student con atributo score y un método que diga si aprobó (mayor o igual a 60).

        var estudiante = new Student(70);
        estudiante.aprobo();

        // 6. Crea una clase BankAccount con atributo balance y un método deposit() que sume el saldo.

         var cuentaBanco = new BankAccount(180000);
         cuentaBanco.saldo();

        // 7. Crea una clase Rectangle con métodos para calcular el área y el perímetro.

        var rectangulo = new Rectangle(10, 2);
        System.out.println(rectangulo.calcularArea());
        System.out.println(rectangulo.calcularParametro());

        // 8. Crea una clase Worker que reciba nombre y salario, y un método para mostrar su salario.

        //seria el mismo get

        // 9. Crea varios objetos Person y guárdalos en un ArrayList.

        ArrayList<Person> personas = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            Person p = new Person("Meursault", 40 + i, "XXXX");
            personas.add(p);
        }



        // 10. Crea una clase Product y un método que aplique un descuento sobre su precio.

        var producto = new Producto("Shampoo", 200000, 10);
        System.out.println(producto.calcularDescuento());
    }
}
