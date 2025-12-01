/*
* ITESS-TICS Estructura y Organizacion de Datos
* Agosto Diciembre 2025
* Docente: Francisco Javier Montecillo Puente
* Tema 2. Estructuras Lineales
*      2.1 Listas
* Problema: Temperatura
* Programador: Kevin Carrillo Bautista
* Fecha: 22 octubre 2025
*
*/
package Tema2.estructuraslineales;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class TestStack {
    public static void main(String[] args) {
        //crear temperaturas
        List<Integer> temp = new ArrayList<>();
        temp.add(23);
        temp.add(25);
        temp.add(36);
        temp.add(21);
        temp.add(29);
        temp.add(37);
        //crear stackk
        Stack<Integer> tempAltas = new Stack<>();
        // agregar n - 1 al stack
        tempAltas.push(temp.size()-1);
        //crear los resultados
        List<Integer> dias = new ArrayList<>();
        dias.add(0);
        dias.add(0);
        dias.add(0);
        dias.add(0);
        dias.add(0);
        dias.add(0);
        //recorrer el arreglo
        for (int i = temp.size()-2; i >= 0; i--) {
            if (temp.get(i) < tempAltas.peek()){
                dias.set(i, tempAltas.peek()-i);
                tempAltas.push(i);
            }
            else{
                while(temp.get(i) > tempAltas.peek()){
                    dias.set(i, tempAltas.peek()-i);
                    tempAltas.pop();
                }
            }
        }
                }
}
