package Dominio.EjercicioClases;

public class Dog {

    private String name;
    private String sonido;

    public Dog(String name, String sonido) {
        this.name = name;
        this.sonido = sonido;
    }

    public Dog() {
        name = "NN";
        sonido = "";
    }

    public String getSonido() {
        return sonido;
    }

    public void setSonido(String sonido) {
        this.sonido = sonido;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void bark() {
        System.out.println(sonido + ", " + sonido + "! ");
    }
}
