package Dominio.EjercicioClases;

public class Book {

    private String author;
    private String title;

    public void presentarse () {
        System.out.println("Nombre del libro:  " + title + ", Nombre del autor: " + author);
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Book(String author, String title) {
        this.author = author;
        this.title = title;
    }

    public Book () {
        author = "NN";
        title = "NN";
    }
}
