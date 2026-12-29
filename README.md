# ClinicaTriaje



Proyecto en Java para gestión de triaje clínico con arquitectura en seis paquetes, pruebas unitarias con JUnit 5 y persistencia dual: CSV (`ArchivoPacientes`) y base de datos orientada a objetos con Neodatis ODB (`RepositorioNeodatis`).

## Estructura del proyecto

- `src/modelo`: `Paciente.java`
- `src/estructuras`: `ColaTriaje.java`
- `src/algoritmos`: `GestorTriaje.java`
- `src/persistencia`: `ArchivoPacientes.java`, `RepositorioNeodatis.java`
- `src/app`: `Main.java`
- `src/pruebas`: `ClinicaTriajeTest.java`
- `lib/neodatis-odb-1.9.30.689.jar`: librería de persistencia Neodatis ODB
- `datos/`: archivos de datos de ejemplo 

## Cómo descargar y ejecutar en Eclipse

1. Descarga el repositorio en ZIP desde **Code → Download ZIP** y extráelo (o clónalo con `git clone https://github.com/JorcelEnrique/ClinicaTriaje.git`).
2. Abre Eclipse y crea un proyecto Java (**File → New → Java Project**) llamado `ClinicaTriaje` (o importa la carpeta si ya tiene configuración).
3. Copia/verifica que existan `src/`, `lib/neodatis-odb-1.9.30.689.jar` y `datos/` dentro del proyecto.
4. Agrega Neodatis al Build Path:
   - Clic derecho en **ClinicaTriaje → Properties → Java Build Path → Libraries**.
   - En **Classpath**, haz clic en **Add JARs...** y selecciona `lib/neodatis-odb-1.9.30.689.jar`.
   - Haz clic en **Apply and Close**.
5. Agrega **JUnit 5** al Build Path si vas a correr las pruebas.
6. Ejecuta:
   - Aplicación principal: clic derecho en `src/app/Main.java` → **Run As → Java Application**.
   - Pruebas: clic derecho en `src/pruebas/ClinicaTriajeTest.java` → **Run As → JUnit Test**.
