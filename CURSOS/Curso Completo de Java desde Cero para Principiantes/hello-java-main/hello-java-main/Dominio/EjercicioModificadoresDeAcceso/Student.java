package Dominio.EjercicioModificadoresDeAcceso;

public class Student {

    private double grade;

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public void isPasssed() {
        if (grade >= 60) {
            System.out.println("Pasaste");
        } else {
            System.out.println("perdiste");
        }
    }

}
