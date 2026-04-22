package main;

public class mascota {

    private String nombre;
    private String tipo;

    public mascota(String nombre, String tipo) {
        this.nombre = nombre;
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void hacerSonido() {
        if (tipo.equalsIgnoreCase("Perro")) {
            System.out.println(nombre + " dice: Guau Guau");
        } else if (tipo.equalsIgnoreCase("Gato")) {
            System.out.println(nombre + " dice: Miau Miau");
        } else {
            System.out.println(nombre + " hace un sonido generico");
        }
    }

}
