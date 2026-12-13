/**
 * Práctica 2: Estructuras de Datos y Algoritmos
 * Autor: Jorge Gómez Almaraz
 */



import java.util.ArrayList;
import java.util.List;


public class Solucion extends SolucionAbs{
    
    @Override 
    public List<Tramo> [] CreaAdyacencia(){
        
        //Lista de Arrays
        List <Tramo> [] ady = new ArrayList[cruces.size()];
        
        for(int i=0; i < ady.length;    i++){
            ady[i] = new ArrayList<Tramo>(); //A cada posicion de la lista le metemos un Arraylist de Tramos
        }

        int u;
        for(int j=0; j < tramos.size();j++){
            u = tramos.get(j).ori;
            ady[u].add(tramos.get(j));
        }

        return ady;
    }

    @Override 
    public void Problema1(){
        for(int i=0; i < servicios.size(); i++){
            Servicio servicio = servicios.get(i);

            double dis_min=Double.MAX_VALUE;
            double distancia;
            int indice_cruce=-1;
            for(int j=0; j < cruces.size(); j++){
                Cruce c = cruces.get(j);
                double dlat = c.lat - servicio.lat;
                if (dlat * dlat < dis_min){
                    distancia = DistQ2(servicio.lon, servicio.lat, c.lon, c.lat);
                    if(distancia < dis_min){
                        dis_min=distancia;
                        indice_cruce=j;
                    }
                } 
            }
            servicio.setCruce(indice_cruce);
        }
    }

    @Override 
    public double[] Dijkstra(List<Tramo>[] ady, int origen){
        int n = ady.length; //numerto total de cruces

        double [] dist = new double [n];    // Creamos la base donde se guardará en cada posición 
                                            // el coste desde origen a un cruce

        for(int i=0;i < n; i++){
            dist[i]=Double.MAX_VALUE;   //llenamos el array de "infinitos"
        }

        dist[origen]=0; //El origen tendra coste 0 para llegar a si mismo

        ListaOrd Q = new ListaOrd (dist);

        Q.actualizar(origen);

        while(!Q.esVacio()){
            int minimo = Q.extraerMin();

            for (int i=0; i<ady[minimo].size();i++){
                Tramo tramo = ady[minimo].get(i);
                int destino = tramo.des;
                double distancia2 = dist[minimo] + tramo.tpo;
                if (distancia2 < dist[destino]){
                    dist[destino] = distancia2;   //Se actualiza la nueva distancia
                    Q.actualizar(destino);
                }
            }
        }

        return dist;
    }


    @Override 
    public void Problema2(List<Tramo>[] ady){
        int n = ady.length;

        // 1. Marcamos los cruces que tienen servicio. La posicion es el cruce y lo que guarda el indice del servicio
        int[] servEnCruce = new int[n];
        for (int i = 0; i < n; i++){
            servEnCruce[i] = -1;
        }
        for (int j = 0; j < servicios.size(); j++){
            int c = servicios.get(j).getCruce();
            if (servEnCruce[c] == -1){ // Si dos servicios coinciden en el mismo cruce, gana el primero
                servEnCruce[c] = j;
            }
        }

        // 2. Creamos dist, Q para reutilizarlos en todos los núcleos
        double[] dist = new double[n];
        for (int i = 0; i < n; i++) {
            dist[i] = Double.MAX_VALUE;
        }
        ListaOrd Q = new ListaOrd(dist);
        // En el array de modificados se guardan las posiciones de los cruces que se ha calculado la distancia 
        int[] modificados = new int[n];

        // 3. Para cada núcleo, lanzamos Dijkstra normal y paramos al encontrar el 1er servicio
        for (int k = 0; k < nucleos.size(); k++) {
            Nucleo nucleo = nucleos.get(k);
            int origen = nucleo.indCruce;
            int numModificados = 0; //Se guarda el número de cruces que se han modificados

            //Empezamos a calcular las distancias del cruce origen al resto de cruces
            dist[origen] = 0;
            modificados[numModificados++] = origen; //Se guarda el cruce modificado
            Q.actualizar(origen);

            int indServicio = -1;
            double tiempoMin = Double.POSITIVE_INFINITY;

            while (!Q.esVacio()) {
                int minimo = Q.extraerMin();  //Cruce

                // PARADA TEMPRANA: el primer servicio que sale de Q es el más cercano
                if (servEnCruce[minimo] != -1) {
                    indServicio = servEnCruce[minimo];
                    tiempoMin = dist[minimo];
                    break;
                }

                for (int i = 0; i < ady[minimo].size(); i++) {
                    Tramo tramo = ady[minimo].get(i);
                    int destino = tramo.des;
                    double distancia2 = dist[minimo] + tramo.tpo;
                    if (distancia2 < dist[destino]) {
                        if (dist[destino] == Double.MAX_VALUE) {
                            modificados[numModificados++] = destino; // Apuntamos este cruce para limpiarlo luego
                        }
                        dist[destino] = distancia2;
                        Q.actualizar(destino);
                    }
                }
            }

            nucleo.setServicio(indServicio, tiempoMin);

            // 4. Limpiamos solo los cruces tocados por este núcleo
            for (int i = 0; i < numModificados; i++) {
                dist[modificados[i]] = Double.MAX_VALUE;
            }
            Q.limpiar();
        }

    }
}
