package Tema1_fundamentos;
import java.util.Scanner;

/**
 * Clase de prueba para los métodos de EDAlgoTP02
 */
public class EDAlgoTP02Test {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int opcion;
        
        do {
            System.out.println("=== MENU DE PRUEBAS - EDAlgoTP02 ===");
            System.out.println("1. Ejercicio 7.10 - Comision por ventas");
            System.out.println("2. Ejercicio 7.11 - Operaciones con arreglos");
            System.out.println("3. Ejercicio 7.12 - Eliminacion de duplicados");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");
            
            opcion = input.nextInt();
            
            switch (opcion) {
                case 1:
                    System.out.println("\n*** EJERCICIO 7.10 - COMISION POR VENTAS ***");
                    EDAlgoTP02.comisionVentas();
                    break;
                    
                case 2:
                    System.out.println("\n*** EJERCICIO 7.11 - OPERACIONES CON ARREGLOS ***");
                    EDAlgoTP02.operacionesArreglos();
                    break;
                    
                case 3:
                    System.out.println("\n*** EJERCICIO 7.12 - ELIMINACION DE DUPLICADOS ***");
                    EDAlgoTP02.eliminacionDuplicados();
                    break;
                    
                case 4:
                    System.out.println("Saliendo del programa...");
                    break;
                    
                default:
                    System.out.println("Opcion no válida. Intente nuevamente.");
            }
            
            if (opcion != 4) {
                System.out.println("\nPresione Enter para continuar...");
                input.nextLine(); // Limpiar buffer
                input.nextLine(); // Esperar Enter
            }
            
        } while (opcion != 4);
        
        input.close();
    }
    
    // Métodos de prueba individuales para cada ejercicio
    public static void pruebaComisionVentas() {
        System.out.println("=== PRUEBA EJERCICIO 7.10 ===");
        EDAlgoTP02.comisionVentas();
    }
    
    public static void pruebaOperacionesArreglos() {
        System.out.println("=== PRUEBA EJERCICIO 7.11 ===");
        EDAlgoTP02.operacionesArreglos();
    }
    
    public static void pruebaEliminacionDuplicados() {
        System.out.println("=== PRUEBA EJERCICIO 7.12 ===");
        EDAlgoTP02.eliminacionDuplicados();
    }
}
