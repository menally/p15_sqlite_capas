import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class RepositorioSQLite {

    private final String urlConexion;

    public RepositorioSQLite(String nombreArchivoDb) {
        this.urlConexion = "jdbc:sqlite:" + nombreArchivoDb;
    }

    public void inicializarTabla() throws SQLException {

        String sql = "CREATE TABLE IF NOT EXISTS registros ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "numero INTEGER, "
                + "texto TEXT, "
                + "nombre TEXT, "
                + "edad INTEGER, "
                + "carrera TEXT, "
                + "semestre INTEGER, "
                + "correo TEXT"
                + ")";

        try (Connection conn = DriverManager.getConnection(urlConexion);
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);

            agregarColumnaSiNoExiste(conn, "nombre", "TEXT");
            agregarColumnaSiNoExiste(conn, "edad", "INTEGER");
            agregarColumnaSiNoExiste(conn, "carrera", "TEXT");
            agregarColumnaSiNoExiste(conn, "semestre", "INTEGER");
            agregarColumnaSiNoExiste(conn, "correo", "TEXT");
        }
    }

    private void agregarColumnaSiNoExiste(
            Connection conn, String columna, String tipo)
            throws SQLException {

        boolean existe = false;

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "PRAGMA table_info(registros)")) {

            while (rs.next()) {
                if (columna.equalsIgnoreCase(rs.getString("name"))) {
                    existe = true;
                    break;
                }
            }
        }

        if (!existe) {
            try (Statement stmt = conn.createStatement()) {
                stmt.execute(
                        "ALTER TABLE registros ADD COLUMN "
                                + columna + " " + tipo);
            }
        }
    }

    public void guardar(Registro registro) throws SQLException {

        String sql = "INSERT INTO registros "
                + "(numero, texto, nombre, edad, carrera, semestre, correo) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(urlConexion);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, registro.getNumero());
            pstmt.setString(2, registro.getTexto());
            pstmt.setString(3, registro.getNombre());
            pstmt.setInt(4, registro.getEdad());
            pstmt.setString(5, registro.getCarrera());
            pstmt.setInt(6, registro.getSemestre());
            pstmt.setString(7, registro.getCorreo());

            pstmt.executeUpdate();
        }
    }

    public List<Registro> listarTodos() throws SQLException {

        String sql = "SELECT id, numero, texto, nombre, edad, "
                + "carrera, semestre, correo FROM registros";

        List<Registro> lista = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(urlConexion);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Registro r = new Registro(
                        rs.getInt("id"),
                        rs.getInt("numero"),
                        rs.getString("texto"),
                        rs.getString("nombre"),
                        rs.getInt("edad"),
                        rs.getString("carrera"),
                        rs.getInt("semestre"),
                        rs.getString("correo")
                );

                lista.add(r);
            }
        }

        return lista;
    }
}