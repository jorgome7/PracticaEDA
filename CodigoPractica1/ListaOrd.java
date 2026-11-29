/**
 * Práctica 1: Estructuras de Datos y Algoritmos
 * Autor: Jorge Gómez Almaraz
 */
    

public class ListaOrd {

    private int [] v;             //Indice de cruces
    private int n;               //Numero de elementos de la lista
    private double [] dist;     //Referencia al array

    //Metodo constructor
    public ListaOrd(double [] dist){
        this.v= new int [dist.length];
        this.n=0;
        this.dist=dist;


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
        //Amplicar espacio si v esta lleno (duplicamos su tamaño)
        if(n==v.length){
            int [] nuevo = new int [v.length * 2];
            for(int i=0;i<n;i++){
                nuevo[i]=v[i];
            }
            v = nuevo;
        }

        //Buscamos la posicion en la que meterlo con busqueda binaria como dice el enunciado
       int inicio=0;
       int fin= n-1;
       int medio;
       int pos = n;
       while(inicio <= fin){
            medio = (inicio + fin)/2;
            if(dist[v[medio]] < dist[c]){
                pos = medio;
                fin = medio - 1;
            }else {
                inicio=medio + 1;
            }
       }

        //Desplazar elementos a la derecha
        for(int i=n;i > pos;i--){
            v[i]=v[i-1];
        }

        v[pos]=c;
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
