import java.util.Scanner;

public class LectorConsola {

    private final Scanner teclado;

    public LectorConsola(Scanner teclado) {
        this.teclado = teclado;
    }

    public Registro pedirRegistro() {

        int numero = leerEntero("Ingresa un número entero: ");

        String texto = leerTexto("Ingresa un texto: ");

        String nombre = leerTexto("Ingresa el nombre: ");

        int edad = leerEntero("Ingresa la edad: ");

        String carrera = leerTexto("Ingresa la carrera: ");

        int semestre = leerEntero("Ingresa el semestre: ");

        String correo = leerTexto("Ingresa el correo: ");

        return new Registro(numero, texto, nombre,
                edad, carrera, semestre, correo);
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return teclado.nextLine();
    }

    private int leerEntero(String mensaje) {

        System.out.print(mensaje);

        while (!teclado.hasNextInt()) {
            System.out.print("Entrada no válida. " + mensaje);
            teclado.next();
        }

        int valor = teclado.nextInt();
        teclado.nextLine();

        return valor;
    }
}

