package Tema1_fundamentos;

import java.util.*;
import java.io.*;

public class arreglos {
    //Datos
    //Constructores
    //Metodos
    public static void main (String [] args) throws IOException {
        //ejercicio 1: solucion del problema juan
        System.out.println(problemaJuan(args));
    }

    public static int problemaJuan (String [] args) throws java.io.IOException{
        
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        
        int num = Integer.parseInt(in.readLine());
        //System.out.println(num);
        
        int numJuanes = 0;
        
        for (int i = 0; i < num; i++) {
            String nombre = in.readLine();
            
            if(nombre.toLowerCase().compareTo("juan") == 0)
                numJuanes++;
            
        }
        return numJuanes;
    }
}
