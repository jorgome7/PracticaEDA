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

    //Sube el elemento en la posición i mientras que sea menor que su padre
    public void subir(int i){
        while(i>0){
            int padre = (i-1)/2;
            if( dist[v[i]] < dist[v[padre]]){
                intercambiar(i,padre);
                i=padre;
            } else {
                break;
            }
        }
    }

    public void intercambiar (int i, int j){
        int tmp = v[i];
        v[i]=v[j];
        v[j]=tmp;

        posicion[v[i]]=i;
        posicion[v[j]]=j;
    }

    // Te devuelve y elimina el cruce con menor distancia (el último)
    public int extraerMin(){
        n--;
        return v[n];   
    }

    //Actualizar posición del cruce c tras disminuit dist[c]
    public void actualizar(int c){
        if (posicion[c] == -1){
            
        }
    }

    
}
