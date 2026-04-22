package main;

public class producto {

    private String nombre;
    private double precio;
    private final double IVA = 0.12;

    public producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public double calcularPrecio() {
        double impuesto = precio * IVA;
        return precio + impuesto;
    }

    @Override
    public String toString() {
        return "El precio final de " + nombre + " es: $" + calcularPrecio();
    }

}
