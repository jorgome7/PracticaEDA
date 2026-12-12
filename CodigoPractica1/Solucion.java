/**
 * Práctica 1: Estructuras de Datos y Algoritmos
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

        // 1. Marcamos en qué cruce está cada servicio (-1 si no hay servicio en ese cruce)
        int[] servEnCruce = new int[n];
        for (int i = 0; i < n; i++) {
            servEnCruce[i] = -1;
        }
        for (int j = 0; j < servicios.size(); j++) {
            int c = servicios.get(j).getCruce();
            if (servEnCruce[c] == -1) { // Si dos servicios coinciden en el mismo cruce, gana el primero
                servEnCruce[c] = j;
            }
        }

        // 2. Creamos dist, Q y tocados UNA sola vez para reutilizarlos en todos los núcleos
        double[] dist = new double[n];
        for (int i = 0; i < n; i++) {
            dist[i] = Double.MAX_VALUE;
        }
        ListaOrd Q = new ListaOrd(dist);
        int[] tocados = new int[n];

        // 3. Para cada núcleo, lanzamos Dijkstra normal y paramos al encontrar el 1er servicio
        for (int k = 0; k < nucleos.size(); k++) {
            Nucleo nucleo = nucleos.get(k);
            int origen = nucleo.indCruce;
            int numTocados = 0;

            dist[origen] = 0;
            tocados[numTocados++] = origen;
            Q.actualizar(origen);

            int indServicio = -1;
            double tiempoMin = Double.POSITIVE_INFINITY;

            while (!Q.esVacio()) {
                int minimo = Q.extraerMin();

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
                            tocados[numTocados++] = destino; // Apuntamos este cruce para limpiarlo luego
                        }
                        dist[destino] = distancia2;
                        Q.actualizar(destino);
                    }
                }
            }

            nucleo.setServicio(indServicio, tiempoMin);

            // 4. Limpiamos SOLO los cruces tocados por este núcleo
            for (int i = 0; i < numTocados; i++) {
                dist[tocados[i]] = Double.MAX_VALUE;
            }
            Q.limpiar();
        }

    }
}
