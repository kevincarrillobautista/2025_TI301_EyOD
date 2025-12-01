/*
* ITESS-TICS Estructura y Organizacion de Datos
* Agosto Diciembre 2025
* Docente: Francisco Javier Montecillo Puente
* Tema 3. Estructuras no Lineales
*      3.1 Recursividad
* Problema: imprimir n veces mi nombre
* Programador: Kevin Carrillo Bautista
* Fecha: 12 noviembre 2025
*
*/
package Tema3_estructurasnolineales;

public class MyNameRecursivo {
    public static int count = 0;
    public static void main(String[] args) {
        printName(5, "Kevin");
    }
    
    public static void printName(int n, String name) {
        if (count > n) {
            count = 0;
            return;
        }
        System.out.println(count + ": " + name);
        count++;
        printName(n, name);
    }
}
