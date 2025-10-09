class GeoUtils {
    static double euclidean(Location a,Location b){
        double dx=b.latitude-a.latitude;
        double dy=b.longitude-a.longitude;
        return Math.sqrt(dx*dx+dy*dy);
    }
}