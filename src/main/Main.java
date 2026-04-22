package main;

public class Main {

    public static void main(String[] args) {
        System.out.println("*** EJERCICIO 1 ***");
        coche coche1 = new coche("Toyota", "Corolla", 2000);
        System.out.println(coche1);
        System.out.println("\n");

        System.out.println("*** EJERCICIO 2 ***");
        rectangulo rectangulo1 = new rectangulo(5, 10);
        System.out.println(rectangulo1);
        System.out.println("\n");

        System.out.println("*** EJERCICIO 3 ***");
        circulo circulo1 = new circulo(5);
        System.out.println(circulo1);
        System.out.println("\n");

        System.out.println("*** EJERCICIO 4 ***");
        estudiante estudiante1 = new estudiante("Juan", 10);
        System.out.println(estudiante1);
        System.out.println("\n");

        System.out.println("*** EJERCICIO 5 ***");
        libro libro1 = new libro("Cien anios de soledad", "Gabriel Garcia Marquez", 496);
        System.out.println(libro1);
        System.out.println("\n");

        System.out.println("*** EJERCICIO 6 ***");
        cuentabancaria cuentabancaria1 = new cuentabancaria(1000.0);
        System.out.println("saldo inicial: $" + cuentabancaria1.getSaldo());
        cuentabancaria1.Depositar(100.00);
        cuentabancaria1.Retirar(500.00);
        System.out.println("\n");

        System.out.println("*** EJERCICIO 7 ***");
        producto producto1 = new producto("telefono", 1000.00);
        System.out.println(producto1);
        System.out.println("\n");

        System.out.println("*** EJERCICIO 8 ***");
        pelicula pelicula1 = new pelicula("Pulp Fiction", "Quentin Tarantino", "Crimen");
        pelicula1.mostrarFicha();
        System.out.println("\n");

        System.out.println("*** EJERCICIO 9 ***");
        Reloj reloj1 = new Reloj(10, 5);
        reloj1.mostrarHora();
        System.out.println("\n");

        System.out.println("*** EJERCICIO 10 ***");
        mascota mascota1 = new mascota("Max", "Perro");
        mascota1.hacerSonido();
    }

}
