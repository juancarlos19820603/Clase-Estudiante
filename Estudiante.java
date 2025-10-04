// Clase Estudiante con métodos sin valor de retorno (void)
public class Estudiante {
    // Atributos de la clase
    private String nombre;
    private int edad;
    private String carrera;
    private double promedio;
    private int semestre;
    private boolean activo;

    // Constructor de la clase
    public Estudiante(String nombre, int edad, String carrera, int semestre) {
        this.nombre = nombre;
        this.edad = edad;
        this.carrera = carrera;
        this.semestre = semestre;
        this.promedio = 0.0;
        this.activo = true;
    }

    // ========== MÉTODOS SIN VALOR DE RETORNO (VOID) ==========

    // 1. Método void para mostrar información del estudiante
    public void mostrarInformacion() {
        System.out.println("\n=== INFORMACIÓN DEL ESTUDIANTE ===");
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Edad: " + this.edad + " años");
        System.out.println("Carrera: " + this.carrera);
        System.out.println("Semestre: " + this.semestre);
        System.out.println("Promedio: " + this.promedio);
        System.out.println("Estado: " + (this.activo ? "Activo" : "Inactivo"));
    }

    // 2. Método void para actualizar el promedio
    public void actualizarPromedio(double nuevoPromedio) {
        if (nuevoPromedio >= 0.0 && nuevoPromedio <= 10.0) {
            this.promedio = nuevoPromedio;
            System.out.println("Promedio actualizado a: " + this.promedio);
        } else {
            System.out.println("Error: El promedio debe estar entre 0.0 y 10.0");
        }
    }

    // 3. Método void para avanzar de semestre
    public void avanzarSemestre() {
        this.semestre++;
        System.out.println(this.nombre + " ha avanzado al semestre " + this.semestre);
    }

    // 4. Método void para cambiar de carrera
    public void cambiarCarrera(String nuevaCarrera) {
        String carreraAnterior = this.carrera;
        this.carrera = nuevaCarrera;
        this.semestre = 1; // Reinicia el semestre al cambiar de carrera
        System.out.println(this.nombre + " ha cambiado de " + carreraAnterior + 
                         " a " + this.carrera + " (semestre reiniciado a 1)");
    }

    // 5. Método void para celebrar cumpleaños
    public void celebrarCumpleanos() {
        this.edad++;
        System.out.println("¡Feliz cumpleaños " + this.nombre + "! Ahora tienes " + 
                          this.edad + " años");
    }

    // 6. Método void para activar/desactivar estudiante
    public void cambiarEstado() {
        this.activo = !this.activo;
        String estado = this.activo ? "activado" : "desactivado";
        System.out.println("El estudiante " + this.nombre + " ha sido " + estado);
    }

    // 7. Método void para mostrar mensaje personalizado
    public void mostrarMensaje(String mensaje) {
        System.out.println("[" + this.nombre + "] dice: " + mensaje);
    }

    // 8. Método void para simular estudio
    public void estudiar(String materia, int horas) {
        System.out.println(this.nombre + " está estudiando " + materia + 
                         " durante " + horas + " horas");
        
        // Simular efecto en el promedio basado en horas de estudio
        if (horas > 2) {
            System.out.println("¡Buen trabajo! Estudiar mucho mejorará tu promedio");
        }
    }

    // 9. Método void para mostrar progreso académico
    public void mostrarProgreso() {
        System.out.println("\n=== PROGRESO ACADÉMICO ===");
        System.out.println("Estudiante: " + this.nombre);
        System.out.println("Carrera: " + this.carrera);
        System.out.println("Semestre actual: " + this.semestre);
        
        if (this.promedio >= 9.0) {
            System.out.println("¡Excelente! Promedio sobresaliente: " + this.promedio);
        } else if (this.promedio >= 7.0) {
            System.out.println("Buen trabajo. Promedio: " + this.promedio);
        } else if (this.promedio > 0) {
            System.out.println("Promedio a mejorar: " + this.promedio);
        } else {
            System.out.println("Aún no tienes promedio registrado");
        }
    }

    // 10. Método void para realizar una acción genérica
    public void realizarAccion(String accion) {
        System.out.println(this.nombre + " está realizando: " + accion);
    }

    // ========== MÉTODOS CON VALOR DE RETORNO (PARA COMPARAR) ==========
    
    // Estos métodos SÍ tienen valor de retorno (para mostrar la diferencia)
    public String getNombre() {
        return this.nombre;
    }
    
    public double getPromedio() {
        return this.promedio;
    }
    
    public boolean estaActivo() {
        return this.activo;
    }
}