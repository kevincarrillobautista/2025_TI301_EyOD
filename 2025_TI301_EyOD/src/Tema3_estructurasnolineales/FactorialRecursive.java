/*
* ITESS-TICS Estructura y Organizacion de Datos
* Agosto Diciembre 2025
* Docente: Francisco Javier Montecillo Puente
* Tema 3. Estructuras no Lineales
*      3.1 Recursividad
* Problema: calcular factorial recursivamente
* Programador: Kevin Carrillo Bautista
* Fecha: 12 noviembre 2025
*
*/ 
package Tema3_estructurasnolineales;

public class FactorialRecursive {
    public static void main(String[] args) {
        System.out.println("n! : " + factn(10));
    }
    public static int factn(int n) {
        if (n == 0)
            return 1;
            return n*factn(n-1);
        }
    }
    

