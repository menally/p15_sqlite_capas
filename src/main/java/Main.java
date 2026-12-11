import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        RepositorioSQLite repo =
                new RepositorioSQLite("p15_registros.db");

        try (Scanner teclado = new Scanner(System.in)) {

            LectorConsola lector = new LectorConsola(teclado);

            repo.inicializarTabla();

            Registro nuevoRegistro = lector.pedirRegistro();

            repo.guardar(nuevoRegistro);

            System.out.println("\nRegistro guardado correctamente.");

            List<Registro> registros = repo.listarTodos();

            System.out.println("\n--- Registros en la base de datos ---");

            for (Registro r : registros) {
                System.out.println(r);
            }

        } catch (SQLException e) {
            System.out.println("Error de SQLite: " + e.getMessage());
        }
    }
}