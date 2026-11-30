package Dominio.EjercicioClases;

public class Student {

    private double score;

    public Student (double score) {
        this.score = score;
    }

    public void setScore (double score) {
        this.score = score;
    }

    public double getScore () {
        return score;
    }

    public void aprobo () {
        if (score < 60) {
            System.out.println("Reprobo");
        } else {
            System.out.println("Aprobo");
        }




    }

}
