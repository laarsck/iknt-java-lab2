import java.util.*;

public class City {
    private String name;
    private Map<String, Integer> routes;

    public City(String name) {
        this.name = name;
        this.routes = new HashMap<>();
    }

    public void addRoute(String cityName, int costs) {
        routes.put(cityName, costs);
    }

    public String toString() {
        return name + " -> " + routesToString();
    }

    private String routesToString() {
        List<String> routeStrings = new ArrayList<>();
        for (Map.Entry<String, Integer> route : routes.entrySet()) {
            routeStrings.add(route.getKey() + ":" + route.getValue());
        }
        return String.join(" ", routeStrings);
    }

    public String getName() {
        return name;
    }

    public Map<String, Integer> getRoutes() {
        return routes;
    }
}

