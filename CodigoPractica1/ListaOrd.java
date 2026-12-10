/**
 * Práctica 1: Estructuras de Datos y Algoritmos
 * Autor: Jorge Gómez Almaraz
 */
    

public class ListaOrd {

    private int [] v;             //Indice de cruces
    private int [] posicion;    //Te dice donde está un cruce en v para no tener que recorrerlo
    private int n;               //Numero de elementos de la lista
    private double [] dist;     //Referencia al array

    //Metodo constructor
    public ListaOrd(double [] dist){
        this.v = new int [dist.length];
        this.posicion = new int [dist.length];
        for(int i=0; i<posicion.length; i++){
            posicion[i]=-1;
        }
        this.n = 0;
        this.dist = dist;

    }

    //Comprueba si v está vacio
    public boolean esVacio(){
        if(n==0)
            return true;
        else 
            return false;
    }

    //Añade en el cruce a v en la posicion correcta
    public void add (int c){
        v[n]=c;
        posicion[c]=n;
        n++;
        

     
    }

    // Te devuelve y elimina el cruce con menor distancia (el último)
    public int extraerMin(){
        n--;
        return v[n];   
    }

    //Actualizar posición del cruce c tras disminuit dist[c]
    public void actualizar(int c){
        int i=0;
        while(i<n && v[i] != c){    //Buscamos en que indice está el cruce
            i++;
        }

        while(i<n-1 && dist[v[i+1]]>= dist[c] ){
            v[i]=v[i+1];    //El de la derecha pasa a estar a la izquieda
            i++;
        }

        v[i]=c;
    }

    
}
