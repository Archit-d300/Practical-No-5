import java.util.*;
class Main{
    public static void main(String[] args){
        Location[] locations={
            new Location("Zero Mile",21.1466,79.0888),
            new Location("Sitabuldi",21.1480,79.0849),
            new Location("Dharampeth",21.1458,79.0717),
            new Location("Ambazari",21.1450,79.0600),
            new Location("Sadar",21.1600,79.0900),
            new Location("Civil Lines",21.1530,79.0800),
            new Location("Itwari",21.1535,79.1000),
            new Location("Lakadganj",21.1550,79.1100)
        };
        int V=locations.length;
        List<Edge> edges=new ArrayList<>();
        for (int i=0;i<V;i++){
            for (int j=0;j<V;j++){
                if (i!=j){
                    double dist=GeoUtils.euclidean(locations[i],locations[j]);
                    edges.add(new Edge(i,j,dist));
                }
            }
        }
        int zeroMileIndex=0;
        double[] shortestDistances=BellmanFord.shortestPaths(V, edges, zeroMileIndex);
        System.out.println("Shortest distances from Zero Mile:");
        for (int i=0;i<V;i++){
            System.out.printf("%s: %.5f km%n",locations[i].name,shortestDistances[i]);
        }
    }
}