public class Main {

    public static void main(String[] args) {
        // Crear algunos estudiantes
        Estudiante estudiante1 = new Estudiante("María García", 20, "Ingeniería en Sistemas", 3);
        Estudiante estudiante2 = new Estudiante("Carlos López", 22, "Medicina", 5);
        
        System.out.println("=== DEMOSTRACIÓN DE MÉTODOS SIN VALOR DE RETORNO ===\n");
        
        // Probando métodos void con el primer estudiante
        System.out.println("--- Acciones de María ---");
        estudiante1.mostrarInformacion();           // Método void
        estudiante1.actualizarPromedio(8.5);        // Método void
        estudiante1.estudiar("Programación", 3);    // Método void
        estudiante1.avanzarSemestre();              // Método void
        estudiante1.celebrarCumpleanos();           // Método void
        estudiante1.mostrarProgreso();              // Método void
        estudiante1.mostrarMensaje("¡Estoy aprendiendo Java!"); // Método void
        
        System.out.println("\n--- Acciones de Carlos ---");
        // Probando métodos void con el segundo estudiante
        estudiante2.mostrarInformacion();           // Método void
        estudiante2.cambiarCarrera("Derecho");      // Método void
        estudiante2.actualizarPromedio(9.2);        // Método void
        estudiante2.mostrarProgreso();              // Método void
        estudiante2.cambiarEstado();                // Método void (desactiva)
        estudiante2.realizarAccion("investigación para su tesis"); // Método void
        
        System.out.println("\n--- Demostrando diferencia con métodos con retorno ---");
        // Usando métodos CON valor de retorno (para comparar)
        String nombreMaria = estudiante1.getNombre();    // Retorna String
        double promedioCarlos = estudiante2.getPromedio(); // Retorna double
        boolean estadoCarlos = estudiante2.estaActivo();   // Retorna boolean
        
        System.out.println("Nombre de María (con retorno): " + nombreMaria);
        System.out.println("Promedio de Carlos (con retorno): " + promedioCarlos);
        System.out.println("¿Carlos está activo? (con retorno): " + estadoCarlos);
        
        System.out.println("\n=== FIN DE LA DEMOSTRACIÓN ===");
    }
    
}
