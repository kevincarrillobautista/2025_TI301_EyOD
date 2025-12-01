package Tema1_fundamentos;
import java.util.Scanner;

/**
 * Clase que contiene las soluciones a los ejercicios del TP02
 * Deitel - Cómo Programar en Java - Página 299
 */
public class EDAlgoTP02 {
    
    // Ejercicio 7.10 - Comisión por ventas
    public static void comisionVentas() {
        Scanner input = new Scanner(System.in);
        int[] contadores = new int[9]; // 9 rangos salariales
        
        System.out.print("Ingrese el numero de vendedores: ");
        int numVendedores = input.nextInt();
        
        // Calcular salarios y contar por rango
        for (int i = 1; i <= numVendedores; i++) {
            System.out.print("Ingrese las ventas totales del vendedor " + i + ": $");
            double ventas = input.nextDouble();
            
            // Calcular salario (200 + 9% de ventas)
            int salario = 200 + (int)(ventas * 0.09);
            
            // Determinar el rango del salario
            if (salario >= 200 && salario <= 299) {
                contadores[0]++;
            } else if (salario >= 300 && salario <= 399) {
                contadores[1]++;
            } else if (salario >= 400 && salario <= 499) {
                contadores[2]++;
            } else if (salario >= 500 && salario <= 599) {
                contadores[3]++;
            } else if (salario >= 600 && salario <= 699) {
                contadores[4]++;
            } else if (salario >= 700 && salario <= 799) {
                contadores[5]++;
            } else if (salario >= 800 && salario <= 899) {
                contadores[6]++;
            } else if (salario >= 900 && salario <= 999) {
                contadores[7]++;
            } else if (salario >= 1000) {
                contadores[8]++;
            }
        }
        
        // Mostrar resultados en formato tabular
        System.out.println("\nDistribucion de salarios por rango:");
        System.out.println("Rango Salarial\t\tCantidad de Vendedores");
        System.out.println("$200-299\t\t" + contadores[0]);
        System.out.println("$300-399\t\t" + contadores[1]);
        System.out.println("$400-499\t\t" + contadores[2]);
        System.out.println("$500-599\t\t" + contadores[3]);
        System.out.println("$600-699\t\t" + contadores[4]);
        System.out.println("$700-799\t\t" + contadores[5]);
        System.out.println("$800-899\t\t" + contadores[6]);
        System.out.println("$900-999\t\t" + contadores[7]);
        System.out.println("$1000 en adelante\t" + contadores[8]);
    }
    
    // Ejercicio 7.11 - Operaciones con arreglos unidimensionales
    public static void operacionesArreglos() {
        // a) Asignar cero a los 10 elementos del arreglo cuentas
        int[] cuentas = new int[10];
        for (int i = 0; i < cuentas.length; i++) {
            cuentas[i] = 0;
        }
        System.out.println("a) Arreglo cuentas inicializado con ceros:");
        mostrarArreglo(cuentas);
        
        // b) Sumar uno a cada elemento del arreglo bono
        int[] bono = new int[15];
        for (int i = 0; i < bono.length; i++) {
            bono[i] = i + 1; // Inicializar con valores
        }
        System.out.println("\nb) Arreglo bono antes de sumar 1:");
        mostrarArreglo(bono);
        
        for (int i = 0; i < bono.length; i++) {
            bono[i] += 1;
        }
        System.out.println("Arreglo bono despues de sumar 1:");
        mostrarArreglo(bono);
        
        // c) Imprimir cinco valores en formato de columnas
        int[] mejoresPuntuaciones = {95, 87, 92, 78, 100};
        System.out.println("\nc) Mejores puntuaciones en formato de columnas:");
        for (int i = 0; i < mejoresPuntuaciones.length; i++) {
            System.out.printf("Puntuacion %d: %d%n", i + 1, mejoresPuntuaciones[i]);
        }
    }
    
    // Método auxiliar para mostrar arreglos
    private static void mostrarArreglo(int[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {
            System.out.printf("Elemento [%d]: %d%n", i, arreglo[i]);
        }
    }
    
    // Ejercicio 7.12 - Eliminación de duplicados
    public static void eliminacionDuplicados() {
        Scanner input = new Scanner(System.in);
        int[] numerosUnicos = new int[5]; // Arreglo para almacenar números únicos
        int contador = 0; // Contador de números únicos ingresados
        
        System.out.println("Ingrese 5 numeros entre 10 y 100:");
        
        for (int i = 0; i < 5; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            int numero = input.nextInt();
            
            // Validar que el número esté en el rango permitido
            if (numero < 10 || numero > 100) {
                System.out.println("Numero fuera de rango. Debe estar entre 10 y 100.");
                i--; // Repetir esta iteración
                continue;
            }
            
            // Verificar si el número es duplicado
            boolean esDuplicado = false;
            for (int j = 0; j < contador; j++) {
                if (numerosUnicos[j] == numero) {
                    esDuplicado = true;
                    break;
                }
            }
            
            // Si no es duplicado, agregarlo al arreglo
            if (!esDuplicado) {
                numerosUnicos[contador] = numero;
                contador++;
                System.out.println("Numero unico agregado: " + numero);
            } else {
                System.out.println("Numero duplicado: " + numero + " (no se agregara)");
            }
            
            // Mostrar el conjunto actual de valores únicos
            System.out.print("Valores unicos hasta ahora: ");
            if (contador == 0) {
                System.out.println("Ninguno");
            } else {
                for (int j = 0; j < contador; j++) {
                    System.out.print(numerosUnicos[j] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
        
        // Mostrar el conjunto final de valores únicos
        System.out.println("=== CONJUNTO FINAL DE VALORES UNICOS ===");
        if (contador == 0) {
            System.out.println("No se ingresaron valores unicos.");
        } else {
            for (int i = 0; i < contador; i++) {
                System.out.print(numerosUnicos[i] + " ");
            }
            System.out.println("\nTotal de valores unicos: " + contador);
        }
    }
}