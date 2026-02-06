HEAD
# SistemaCitas
Proyecto en Java desarrollado para la materia de Programación, que incluye el diseño mediante diagramas de flujo y diagrama de clases, así como su implementación y ejecución en consola usando Java 11.

# Sistema de Administración de Citas

Aplicación de consola desarrollada en Java que simula un sistema de administración de citas para un consultorio clínico.

## Instalación y configuración

Requisitos:
- Java JDK 11 o superior
- Git (opcional)

Compilación:

```bash
javac -d out src/Main.java src/model/*.java src/service/*.java
jar cfe dist/SistemaCitas.jar Main -C out .
Ejecución:

bash
Copiar código
java -jar dist/SistemaCitas.jar
Uso del programa
El sistema solicita credenciales de administrador.
Una vez autenticado, se puede:

Dar de alta doctores

Dar de alta pacientes

Crear citas

Listar información almacenada

La información se guarda en archivos CSV dentro de la carpeta db.

Créditos
Desarrollado por Eugenio Tapia.

Licencia
Uso académico.

yaml
Copiar código

---

# PASO FINAL 4️⃣ – Wiki de GitHub (lo que te van a calificar)

En la pestaña **Wiki** crea estas páginas:

---

### 📄 Acerca de

> Sistema de Administración de Citas es una aplicación de consola desarrollada en Java que permite registrar doctores, pacientes y gestionar citas médicas, almacenando la información en archivos CSV.

---

### 📄 Proyecto

Incluye:
- Diagrama de flujo (el del avance 1)
- Explicación de clases:

**Main**  
Controla el flujo del sistema y el menú principal.

**Doctor / Paciente / Cita**  
Modelos que representan las entidades del sistema.

**DoctorService / PacienteService / CitaService**  
Gestionan la lógica de negocio y la persistencia de datos.

**AuthService**  
Controla el acceso mediante usuario y contraseña.

---

### 📄 Guías

Pasos para ejecutar:

1. Clonar el repositorio
2. Compilar el proyecto
3. Ejecutar el archivo JAR
4. Usar el menú para administrar citas
 crear_cita
