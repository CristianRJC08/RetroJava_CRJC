package main;

public class estudiante {

    private String nombre;
    private int calificacion;

    public estudiante(String nombre, int calificacion) {
        this.nombre = nombre;
        this.calificacion = calificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCalificacion() {
        return calificacion;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCalificacion(int calificacion) {
        this.calificacion = calificacion;
    }

    public String estado(int calificacion) {
        if (calificacion >= 6) {
            return "Aprobado";
        } else {
            return "Reprobado";
        }
    }

    @Override
    public String toString() {
        return "El estudiante " + nombre + " ha sido " + estado(calificacion);
    }

}
