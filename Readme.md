# Documentación 

## 1. Estructura

p15_sqlite_capas/

    ├── pom.xml

    ├── p15_registros.db                 <-- Se crea automáticamente al ejecutar

        └── src/
    
        └── main/
    
        └── java/
    
            ├── Registro.java          <-- Solo modela los datos (1 número y 1 texto)
    
            ├── LectorConsola.java     <-- Solo pide y valida datos en consola
    
            ├── RepositorioSQLite.java <-- Solo crea tabla, guarda y consulta en SQLite
    
            └── Main.java              <-- Solo coordina el flujo del programa


## Paso a paso de lo que ocurre al ejecutar Main

- Preparación de la base de datos: Main invoca RepositorioSQLite.inicializarTabla() para crear la tabla registros en p15_registros.db si aún no existe.

- Captura de datos: Main pide a LectorConsola que solicite un número entero (validando la entrada) y una cadena de texto al usuario.

- Creación del modelo: LectorConsola construye y devuelve un objeto Registro con ambos valores.

- Persistencia: Main envía ese Registro a RepositorioSQLite.guardar(...), que lo inserta de forma segura en SQLite usando PreparedStatement.

- Consulta y salida: Main llama a RepositorioSQLite.listarTodos() para recuperar todos los registros guardados hasta el momento y los imprime en consola.

## Flujo del proyecto

Este proyecto separa la entrada de datos, el modelo de información, la base de datos y la coordinación general en clases independientes:

```text
[Usuario en consola]
        │
        ▼
  LectorConsola  ──▶ pide y valida (número + texto)
        │
        ▼
     Registro    ──▶ empaqueta los datos en un objeto
        │
        ▼
RepositorioSQLite ──▶ crea tabla, guarda (INSERT) y consulta (SELECT) en p15_registros.db
        │
        ▼
      Main       ──▶ coordina el orden de ejecución y muestra resultados en consola