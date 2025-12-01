/*
* ITESS-TICS Estructura y Organizacion de Datos
* Agosto Diciembre 2025
* Docente: Francisco Javier Montecillo Puente
* Tema 3. Estructuras no Lineales
*         Adjacency List for a Tree
* Problema: Dado un arreglo sumar sus elementos
* Programador: Kevin Carrillo Bautista
* Fecha: 26 noviembre 2025
*
*/
package Tema3_estructurasnolineales;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author kevin
 */
public class GraphAdjacencyList {
   private List<List<Integer>> graph; // Lista de adyacencia
   private int n; // numero de vertices

    public GraphAdjacencyList(int n) {
        this.n = n;
        
        graph = new ArrayList<>();
        for (int i = 0; i < n; i++)
            graph.add (new ArrayList<>());
    }
    public void addEdge(int u, int v) {
        graph.get(u).add(v);
        graph.get(v).add(u);
    }
    public void printGraph() {
        int node = 0;
        for (var al:graph) { //iterators!!!
            System.out.print(node + ":");
            for(var i:al) {
                System.out.print(i + ",");
            }
            node++;
            System.out.println("");
        }
    }
   
    public int depth(int p) {
        // is root
        if (p == 0)
            return 0;
        return 1 + depth (graph.get(p).get(0));
    }
}
