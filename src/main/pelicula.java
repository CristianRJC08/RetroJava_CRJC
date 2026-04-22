package main;

public class pelicula {

    private String titulo;
    private String director;
    private String genero;

    public pelicula(String titulo, String director, String genero) {
        this.titulo = titulo;
        this.director = director;
        this.genero = genero;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDirector() {
        return director;
    }

    public String getGenero() {
        return genero;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void mostrarFicha() {
        System.out.println("--- FICHA TECNICA ---");
        System.out.println("Titulo: " + titulo);
        System.out.println("Director: " + director);
        System.out.println("Genero: " + genero);
        System.out.println("---------------------");
    }

}
