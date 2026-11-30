package basic.c08_oop;

/*
Clase 62 - Ejercicios: Herencia
Vídeo: https://youtu.be/JOAqpdM36wI?t=24373
*/


import Dominio.EjerciciosHerencia.*;

public class InheritanceExercises {

    public static void main(String[] args) {

        // 1. Crea una clase Vehicle con un método move(). Luego crea una subclase Car que herede de Vehicle y agrega el método honk().

        Car car = new Car();
        car.move();
        car.honk();

        // 2. Define una clase Person con los atributos name y age. Luego crea una clase Student que agregue el atributo grade y un método study().

        Student estudiante = new Student(3, "Pedro", 18);
        System.out.println(estudiante.getGrade() + estudiante.getName() + estudiante.getAge());

        // 3. Crea una clase Animal con el método makeSound(). Haz que Dog diga “Woof” y Cat diga “Meow” sobrescribiendo ese método.

        Cat cat = new Cat();
        Dog dog = new Dog();

        cat.makeSound();
        dog.makeSound();

        // 4. La clase Employee tiene los atributos name y salary. Manager hereda de Employee y agrega el atributo department.

        Manager manager = new Manager();
        manager.setName("Julian");
        manager.setSalary(1000000);
        manager.setDepartment("Sistemas");

        System.out.println(manager.getName() + ", " + manager.getDepartment() + ", " + manager.getSalary());

        // 5. Crea una clase abstracta Shape con un método calculateArea(). Luego implementa ese método en Circle y Rectangle.

        Rectangle rectangle = new Rectangle();
        Circle circle = new Circle();

        circle.calculateArea();
        rectangle.calculateArea();


        // 6. Crea una clase Bird con el método fly(). Luego crea Eagle que sobrescriba fly() pero también llame al método original con super.fly().

        Eagle eagle = new Eagle();
        eagle.fly();



        // 7. Haz una clase Device con un constructor que imprima “Device created”. Luego crea Phone que herede de Device y en su constructor imprima “Phone ready”.

        Phone phone = new Phone();

        // 8. Account tiene un saldo y métodos para deposit() y withdraw(). SavingsAccount hereda y agrega un método addInterest().

        SavingAccount savingAccount = new SavingAccount();
        savingAccount.deposit();
        savingAccount.withdraw();
        savingAccount.addInterest();

        // 9. Crea una clase Vehicle y tres subclases: Car, Bike y Truck, cada una con un método describe() sobrescrito.

        // 10. Crea un ArrayList<Animal> que contenga instancias de Dog, Cat y Bird. Recorre la lista y llama a makeSound().
    }
}
