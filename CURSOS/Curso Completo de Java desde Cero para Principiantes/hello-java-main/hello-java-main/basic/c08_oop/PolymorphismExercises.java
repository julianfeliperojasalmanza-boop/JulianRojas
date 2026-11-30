package basic.c08_oop;

/*
Clase 64 - Ejercicios: Polimorfismo
Vídeo: https://youtu.be/JOAqpdM36wI?t=25474
*/

import Dominio.EjerciciosPolimorfismo.*;
import Dominio.EjerciciosPolimorfismo.Character;

import java.util.ArrayList;

public class PolymorphismExercises {

    public static void main(String[] args) {

        // 1. Crea una clase Animal con el método makeSound(). Luego crea subclases Dog, Cat y Cow que sobrescriban ese método con sonidos diferentes. Llama al método desde una lista de Animal.

        var gato = new Cat();
        var perro = new Dog();
        var vaca = new Cow();
        Animal animal = new Animal();

        gato.makeSound();
        perro.makeSound();
        vaca.makeSound();
        animal.makeSound();


        // 2. Crea una clase Shape con el método calculateArea(). Luego implementa subclases Circle y Rectangle con sus propias fórmulas. Usa una lista de Shape para recorrer e imprimir el área de varias figuras.

        ArrayList<Shape> figuras = new ArrayList<>();
        figuras.add(new Circle(3));
        figuras.add(new Rectangle(10, 5));

        for (int i = 0; i < figuras.size(); i++) {
            figuras.get(i).calculateArea();
        }

        // 3. Crea una clase Printer con varios métodos print() sobrecargados que acepten diferentes tipos de parámetros (String, int, double). Llama a cada uno desde main.

        Printer printer = new Printer();
        printer.print("hola mundo");
        printer.print(18);
        printer.print(23.31313231);

        // 4. Crea una clase Greeter con dos métodos greet(): uno que salude con “Hello”, y otro que reciba un nombre y salude con “Hello, [nombre]”.

        Gretter greeter = new Gretter();
        greeter.greet();
        greeter.greet("Julian Felipe");

        // 5. Crea una clase Vehicle con un método start(). Luego crea Car, Bike y Truck que sobrescriban ese método. Recorre una lista ArrayList<Vehicle> para llamar a start() en cada uno.

        ArrayList<Vehicle> vehiculos = new ArrayList<>();
        vehiculos.add(new Car());
        vehiculos.add(new Motorcycle());

        for (int i = 0; i < vehiculos.size(); i++) {
            System.out.println(vehiculos.get(i).start());
        }

        // 6. Crea una clase Notification con método send(), y subclases EmailNotification, SMSNotification. Luego crea una función sendNotification(Notification n) que reciba cualquier tipo y lo ejecute.


        // 7. Crea una función showAnimalType(Animal animal) que imprima el tipo de animal. Pasa diferentes subclases (Dog, Cat, Horse) para que cada una imprima su tipo con su propio getType() sobrescrito.

        ArrayList<Animal> animals = new ArrayList<>();
        animals.add(new Cat());
        animals.add(new Dog());
        animals.add(new Cow());

        for (int i = 0; i < animals.size(); i++) {
            System.out.println(animals.get(i).type());
        }

        // 8. Crea una clase Converter con métodos convert(int), convert(double), y convert(String) que devuelvan diferentes formatos de texto.

        Converter converter = new Converter();
        converter.convert("David");
        converter.convert(4432);
        converter.convert(23.4345);

        // 9. Crea una clase Product con el método getPrice(). Luego, Book y Electronic deben sobrescribirlo con su propia lógica de descuento. Recorre una lista de Product e imprime el precio final de cada uno.

        ArrayList<Product> products= new ArrayList<>();

        products.add(new Book());
        products.add(new Electronic());
        products.add(new Product());

        for (int i = 0; i < products.size(); i++) {
            products.get(i).getPrice();
        }

        // 10. Crea una clase Character con método attack(). Luego crea subclases Warrior, Archer, Mage con ataques diferentes. En main, crea un array de Character y llama a attack() para cada uno.

        ArrayList<Character> characters = new ArrayList<>();
        characters.add(new Warrior());
        characters.add(new Archer());
        characters.add(new Mage());

        for (int i = 0; i < characters.size(); i++) {
            characters.get(i).Attack();
        }

    }
}
