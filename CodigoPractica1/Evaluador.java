/**
 * Práctica 1: Estructuras de Datos y Algoritmos
 * Autor: Jorge Gómez Almaraz
 */


import java.io.IOException;
import java.util.Scanner;

public class Evaluador {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Ruta de datos: ");
        String dir = sc.nextLine();

        System.out.println("Numero de repeticiones ");
        int rep = sc.nextInt();

        System.out.println("Guardar resultados: Si(1) No(0) ");
        int guardar = sc.nextInt();

        //Instanciamos Solucion
        Solucion sol = new Solucion();

        long inicio, tLec=0, tAdy=0, tP1=0, tP2=0;
        for(int i= 0; i < rep; i++){

            System.out.println("------------------- REPETICION " + i + " ------------------");

            //ETAPA 1: LECTURA
            inicio=System.nanoTime();
            try {
                sol.LeeFicheros(dir);
            } catch (IOException e) {
                e.printStackTrace();                }
            tLec = tLec + (System.nanoTime() - inicio);
            

            //ETAPA 2: CREA ADYACENCIA (GRAFO)
            inicio=System.nanoTime();
            var ady = sol.CreaAdyacencia();
            tAdy = tAdy + (System.nanoTime() - inicio);


            //ETAPA 3: PROBLEMA 1
            inicio=System.nanoTime();
            sol.Problema1();
            tP1 = tP1 + (System.nanoTime() - inicio);

            //ETAPA 4: PROBLEMA 2
            inicio=System.nanoTime();
            sol.Problema2(ady);
            tP2 = tP2 + (System.nanoTime() - inicio);

        }

        System.out.println("Lectura tiempo promedio: " + (tLec / rep)  + " ns");
        System.out.println("CreaAdyacencia tiempo promedio: " + (tAdy / rep) + " ns");
        System.out.println("Problema1 tiempo promedio: " + (tP1  / rep) + " ns");
        System.out.println("Problema2 tiempo promedio: " + (tP2  / rep) + " ns");

        if(guardar == 1){
            try {
                sol.EscribeResultados(dir);
            } catch (IOException e) {
                e.printStackTrace();
             }
        }

        sc.close();

    }
    
}
