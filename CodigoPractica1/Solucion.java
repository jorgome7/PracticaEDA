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
                distancia = DistQ2(servicio.lon, servicio.lat, c.lon, c.lat);
                if(distancia < dis_min){
                    dis_min=distancia;
                    indice_cruce=j;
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

        for(int i=0; i<n; i++){
            Q.add(i);
        }

        Q.actualizar(origen);

        while(!Q.esVacio()){
            int minimo = Q.extraerMin();

            if (dist[minimo] == Double.MAX_VALUE) {
                break;
            }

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
        
        // Recorremos todos los nucleos para ir asignadoles un servicio
        for(int i=0; i<nucleos.size(); i++){
            Nucleo nucleo = nucleos.get(i);

            // Saco las distancias que hay desde el cruce del nucleo al resto de cruces
            double [] dist= Dijkstra(ady, nucleo.indCruce);

            //Buscamos cual es el servicios con menos tiempo
            double tiempo_min = Double.POSITIVE_INFINITY;
            int indice_min=-1;
            for(int j=0; j<servicios.size(); j++){
                Servicio servi = servicios.get(j);
                int cruceServicio = servi.getCruce(); //Cruce donde está el servicio

                if (dist[cruceServicio] < Double.MAX_VALUE && dist[cruceServicio] < tiempo_min) {
                    tiempo_min = dist[cruceServicio];
                    indice_min = j;
                }
            }

            nucleo.setServicio(indice_min,tiempo_min);
        }

    }

    
}
