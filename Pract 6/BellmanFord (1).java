import java.util.*;
class BellmanFord {
    static double[] shortestPaths(int V,List<Edge> edges,int src){
        double[] dist=new double[V];
        Arrays.fill(dist,Double.POSITIVE_INFINITY);
        dist[src]=0;
        for (int i=1;i<V;i++) {
            for (Edge edge:edges) {
                if (dist[edge.src]+edge.weight<dist[edge.dest]){
                    dist[edge.dest]=dist[edge.src]+edge.weight;
                }
            }
        }
        for (Edge edge:edges){
            if (dist[edge.src]+edge.weight<dist[edge.dest]){
                System.out.println("Graph contains negative weight cycle");
            }
        }
        return dist;
    }
}