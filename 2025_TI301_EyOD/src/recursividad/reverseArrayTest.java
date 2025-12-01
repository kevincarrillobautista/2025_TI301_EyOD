 /*
*ITESS-TICS 20225 Estructura y Organización de Datos
*Agosto Dicimebre 2025
*Docente:Francisco Javier Montecillo Puente
*Descripción:Unidad 3 estructura no lineales 
        3.1 recursividad
*objetivo: Clase de testeo que revierte el orden de un arreglo
*Programador: Kevin Carrillo Bautista
*Fecha:30/11/2025
 */
package recursividad;

public class reverseArrayTest {
     public static void main(String[] args) {
    int [] array1 = {4,8,4,7,9};
    int [] array2 = {1,2,3,4};
    int [] array3 = {5,3,5,6,9,0};
    
         System.out.println("Arreglos invertido:");
        reverseArray.reverseArray(array1, 0, 4);
        reverseArray.reverseArray(array2, 0, 3);
        reverseArray.reverseArray(array3, 0, 5);
        reverseArray.print(array1);
        reverseArray.print(array2);
        reverseArray.print(array3);

    }
}
