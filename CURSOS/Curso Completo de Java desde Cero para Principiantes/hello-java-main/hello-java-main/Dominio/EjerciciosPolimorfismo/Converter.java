package Dominio.EjerciciosPolimorfismo;

public class Converter {

    public String  convert (String string) {
        return string;
    }

    public String convert (int entero) {
        return Integer.toString(entero);
    }

    public String convert (double doble) {
        return Double.toString(doble);
    }

}
