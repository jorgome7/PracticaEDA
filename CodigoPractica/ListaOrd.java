/**
 * Práctica 2: Estructuras de Datos y Algoritmos
 * Autor: Jorge Gómez Almaraz
 */
    

public class ListaOrd {

    private int [] v;             //Indice de cruces
    private int [] posicion_v;    //Te dice donde está un cruce en v para no tener que recorrerlo
    private int n;               //Numero de elementos de la lista
    private double [] dist;     //Referencia al array

    //Metodo constructor
    public ListaOrd(double [] dist){
        this.v = new int [dist.length];
        this.posicion_v = new int [dist.length];
        for(int i=0; i<posicion_v.length; i++){
            posicion_v[i]=-1;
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

     //Inserta el cruce si no estaba, olo recoloca si ya estaba
    public void actualizar(int cruce){
        if (posicion_v[cruce] == -1){
            v[n] = cruce;
            posicion_v[cruce] = n;
            n++;
        }
        subir(posicion_v[cruce]);
        
    }

    //Sube el elemento en la posición i mientras que sea menor que su padre
    private void subir(int indice){
        while(indice>0){
            int padre = (indice-1)/2;
            if( dist[v[indice]] < dist[v[padre]]){
                intercambiar(indice,padre);
                indice=padre;
            } else {
                break;
            }
        }
    }

    //Baja el elemento en la posicion indice mientras sea mayor que alguno de sus hijos
    private void bajar(int indice) {
        while (true) {
            int hijo_izq = 2 * indice + 1;
            int hijo_der = 2 * indice + 2;
            int indice_menor = indice;

            if (hijo_izq < n && dist[v[hijo_izq]] < dist[v[indice_menor]]) {
                indice_menor = hijo_izq;
            }
            if (hijo_der < n && dist[v[hijo_der]] < dist[v[indice_menor]]) {
                indice_menor = hijo_der;
            }

            if (indice_menor != indice) {
                intercambiar(indice, indice_menor);
                indice = indice_menor;
            } else {
                break;
            }
        }
    }

    //Intermcabia v[indice_i] y v[indice_j], actualizando tambien su posicion en el array posicion[]
    private void intercambiar (int indice_i, int indice_j){
        int tmp = v[indice_i];
        v[indice_i]=v[indice_j];
        v[indice_j]=tmp;

        int cruce_i = v[indice_i];
        int cruce_j = v[indice_j];

        posicion_v[cruce_i]=indice_i;
        posicion_v[cruce_j]=indice_j;
    }

    //Te devuelve y elimina el cruce con menor distancia
    public int extraerMin(){
        int min = v[0];
        posicion_v[min] = -1;
        n--;

        if (n != 0) {
            v[0] = v[n];
            posicion_v[v[0]] = 0;
            bajar(0); //bajamos la raiz porque no es el mínimo
        }

        return min;  
    }

    //Vacía el montículo limpiando solo los elementos que quedaron dentro
    public void limpiar() {
        for (int i = 0; i < n; i++) {
            posicion_v[v[i]] = -1;
        }
        n = 0;
    }
}
