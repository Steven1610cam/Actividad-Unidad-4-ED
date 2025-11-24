package grafos;

import org.jgrapht.Graph;
import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;
/**
 *
 * @author STEVEN AF
 */
public class GrafoRutas {

    public static void ejecutar() {

        Graph<String, DefaultWeightedEdge> mapa =
                new SimpleDirectedWeightedGraph<>(DefaultWeightedEdge.class);

        mapa.addVertex("A");
        mapa.addVertex("B");
        mapa.addVertex("C");
        mapa.addVertex("D");

        mapa.setEdgeWeight(mapa.addEdge("A", "B"), 3);
        mapa.setEdgeWeight(mapa.addEdge("A", "C"), 5);
        mapa.setEdgeWeight(mapa.addEdge("B", "D"), 4);
        mapa.setEdgeWeight(mapa.addEdge("C", "D"), 2);

        var dijkstra = new DijkstraShortestPath<>(mapa);

        System.out.println("\n--- Ruta más corta en el Grafo ---");
        System.out.println(dijkstra.getPath("A", "D"));
    }
}
