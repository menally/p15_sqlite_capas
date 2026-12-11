public class Registro {

    private final int id;
    private final int numero;
    private final String texto;
    private final String nombre;
    private final int edad;
    private final String carrera;
    private final int semestre;
    private final String correo;

    public Registro(int numero, String texto, String nombre,
                    int edad, String carrera, int semestre,
                    String correo) {

        this(0, numero, texto, nombre, edad,
                carrera, semestre, correo);
    }

    public Registro(int id, int numero, String texto,
                    String nombre, int edad, String carrera,
                    int semestre, String correo) {

        this.id = id;
        this.numero = numero;
        this.texto = texto;
        this.nombre = nombre;
        this.edad = edad;
        this.carrera = carrera;
        this.semestre = semestre;
        this.correo = correo;
    }

    public int getId() {
        return id;
    }

    public int getNumero() {
        return numero;
    }

    public String getTexto() {
        return texto;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getCarrera() {
        return carrera;
    }

    public int getSemestre() {
        return semestre;
    }

    public String getCorreo() {
        return correo;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " | Número: " + numero
                + " | Texto: " + texto
                + " | Nombre: " + nombre
                + " | Edad: " + edad
                + " | Carrera: " + carrera
                + " | Semestre: " + semestre
                + " | Correo: " + correo;
    }
}