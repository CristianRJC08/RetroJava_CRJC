
package main;


public class circulo {
    private double radio;

    public circulo(double radio) {
        this.radio = radio;
    }
    
    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }
    
    public double calcularArea(double radio){
        return Math.PI * radio * radio;
    }
    
    public double calcularPerimetro (double radio){
        return 2 * Math.PI * radio;
    } 

    @Override
    public String toString() {
        return "El area del circulo es: "+calcularArea(radio)+ " y el perimetro es: " + calcularPerimetro(radio);
    }
    
    
}
