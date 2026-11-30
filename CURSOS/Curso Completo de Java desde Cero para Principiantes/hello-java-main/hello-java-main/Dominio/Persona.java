package Dominio;

public class Persona {

    //Atributos

    private String nombre = "";
    private String correo;
    private int edad = 0;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public static void saludar(String nombre, int edad) {
        System.out.println("HOLAAA, mi nombre es " + nombre + " y tengo " + edad + " años");
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
}
