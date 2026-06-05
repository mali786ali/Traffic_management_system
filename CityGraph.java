import java.util.ArrayList;
import java.util.HashMap;

public class CityGraph {

    private HashMap<String, ArrayList<String>> cityMap;
    public CityGraph() {
        cityMap = new HashMap<>();
    }



    public void addIntersection(String intersection) {

        if (!cityMap.containsKey(intersection)) {
            cityMap.put(intersection, new ArrayList<>());
        }
    }

    public void addRoad(String source, String destination) {

        addIntersection(source);
        addIntersection(destination);

        cityMap.get(source).add(destination);
        cityMap.get(destination).add(source);

        System.out.println("Road Added Between "
                + source + " and " + destination);
    }


    public void removeRoad(String source, String destination) {

        if (cityMap.containsKey(source)) {
            cityMap.get(source).remove(destination);
        }

        if (cityMap.containsKey(destination)) {
            cityMap.get(destination).remove(source);
        }

        System.out.println("Road Removed Between "
                + source + " and " + destination);
    }

    public boolean containsIntersection(String intersection) {

        return cityMap.containsKey(intersection);
    }

    public ArrayList<String> getNeighbors(String intersection) {

        if (cityMap.containsKey(intersection)) {
            return cityMap.get(intersection);
        }

        return new ArrayList<>();
    }

    public void displayMap() {

        System.out.println("\n===== CITY MAP =====");

        for (String intersection : cityMap.keySet()) {

            System.out.print(intersection + " -> ");

            ArrayList<String> neighbors =
                    cityMap.get(intersection);

            for (String neighbor : neighbors) {

                System.out.print(neighbor + " ");
            }

            System.out.println();
        }

        System.out.println("====================");
    }

    public int getTotalIntersections() {

        return cityMap.size();
    }

    public int getTotalRoads() {

        int roads = 0;

        for (ArrayList<String> neighbors : cityMap.values()) {
            roads += neighbors.size();
        }

        return roads / 2;
    }

    public void displayStatistics() {

        System.out.println("\n===== CITY STATS =====");

        System.out.println("Total Intersections : "
                + getTotalIntersections());

        System.out.println("Total Roads : "
                + getTotalRoads());

        System.out.println("======================");
    }

    public HashMap<String, ArrayList<String>> getCityMap() {
        return cityMap;
    }
}