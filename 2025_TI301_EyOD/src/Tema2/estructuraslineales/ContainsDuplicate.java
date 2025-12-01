/*
* ITESS-TICS Estructura y Organizacion de Datos
* Agosto Diciembre 2025
* Docente: Francisco Javier Montecillo Puente
* Tema 2. Estructuras Lineales
*      2.1 Listas
* Problema: ContainsDuplicate
* Programador: Kevin Carrillo Bautista
* Fecha: 17 octubre 2025
*
*/
package Tema2.estructuraslineales;

import java.util.ArrayList;
import java.util.List;

public class ContainsDuplicate {
    public static void main(String[] args) {
        int n = 10; //cantidad de numeros
        int N = 10; //rango de numeros 0...N-1
        List<Integer> nums = generateNums(10, 100);
        print(nums);
        System.out.println("Contains duplicate? " + containsDuplicate(nums));
    }
    
    public static void print(List<Integer> nums) {
        System.out.println(nums.toString());
    }
    
    public static List<Integer> generateNums(int n, int N){
        List<Integer> nums = new ArrayList<>();
        
        for (int i = 0; i < n; i++)
            nums.add( (int) (Math.random()*N) );
        
        return nums;
    }
    
    public static boolean containsDuplicate(List<Integer> nums){
        for (int i = 0; i < nums.size() - 1; i++) {
            for (int j = i+1; j < nums.size(); j++) {
                if (nums.get(i) == nums.get(j)) 
                    return true;
            }
        }
        
        return false;
    }
}
