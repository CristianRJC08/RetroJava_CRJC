package main;

public class Reloj {

    private int horas;
    private int minutos;

    public Reloj(int horas, int minutos) {
        this.horas = horas;
        this.minutos = minutos;
    }

    public int getHoras() {
        return horas;
    }

    public int getMinutos() {
        return minutos;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public void setMinutos(int minutos) {
        this.minutos = minutos;
    }

    public void mostrarHora() {
        System.out.println(String.format("%02d:%02d", horas, minutos));
    }

}
