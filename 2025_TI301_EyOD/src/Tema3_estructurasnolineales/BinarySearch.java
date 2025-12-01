/*
* ITESS-TICS Estructura y Organizacion de Datos
* Agosto Diciembre 2025
* Docente: Francisco Javier Montecillo Puente
* Tema 3. Estructuras no Lineales
*      3.1 Recursividad
* Problema: Dado un arreglo ordenado determinar si existe el numero target en el arreglo
* Programador: Kevin Carrillo Bautista
* Fecha: 19 noviembre 2025
*
*/
package Tema3_estructurasnolineales;

public class BinarySearch {

    /**
     * Returns true if the target value is found in the indicated portion of the data array.
     * This search only considers the array portion from data[low] to data[high] inclusive.
     */
    public static boolean binarySearch(int[] data, int target, int low, int high) {
        if (low > high)
            return false;    // interval empty; no match
        else {
            int mid = (low + high) / 2;
            if (target == data[mid])
                return true;    // found a match
            else if (target < data[mid])
                return binarySearch(data, target, low, mid - 1);   // recur left of the middle
            else
                return binarySearch(data, target, mid + 1, high);  // recur right of the middle
        }
    }
    
    // Método main para probar la búsqueda binaria
    public static void main(String[] args) {
        int[] data = {2, 4, 5, 7, 8, 9, 12, 14, 17, 19, 22, 25, 27, 28, 33, 37};
        int target = 22;
        
        boolean found = binarySearch(data, target, 0, data.length - 1);
        System.out.println("Target " + target + " found: " + found);
        
        // Prueba con un valor que no existe
        target = 50;
        found = binarySearch(data, target, 0, data.length - 1);
        System.out.println("Target " + target + " found: " + found);
    }
}

