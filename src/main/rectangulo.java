
package main;


public class rectangulo {
    private int ancho;
    private int alto;

    public rectangulo(int ancho, int alto) {
        this.ancho = ancho;
        this.alto = alto;
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }

    public void setAncho(int ancho) {
        this.ancho = ancho;
    }

    public void setAlto(int alto) {
        this.alto = alto;
    }
    
    public double calcularArea(int ancho, int alto){
        return ancho * alto;
    }

    @Override
    public String toString() {
        return "El area del rectagulo es: " + calcularArea(ancho, alto);
    }
    
    
}
