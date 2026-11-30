package Dominio.EjerciciosHerencia;

public class Student extends Person{

    private double grade;

    public Student(double grade, String name, int age) {
        this.grade = grade;
        setName(name);
        setAge(age);
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public void estudy() {
        System.out.println("Estudiando...");
    }


}
