import java.util.*;

class Node implements Comparable<Node> {

    String city;
    int distance;

    public Node(String city, int distance) {
        this.city = city;
        this.distance = distance;
    }

    public int compareTo(Node other) {
        return this.distance - other.distance;
    }
}

public class DijkstraExample {

    private Map<String, List<Node>> graph = new HashMap<>();

    public DijkstraExample() {

        graph.put("Edinburgh", Arrays.asList(
                new Node("Stirling", 50),
                new Node("Perth", 100)
        ));

        graph.put("Stirling", Arrays.asList(
                new Node("Edinburgh", 50),
                new Node("Perth", 40),
                new Node("Glasgow", 50)
        ));

        graph.put("Perth", Arrays.asList(
                new Node("Stirling", 40),
                new Node("Dundee", 60),
                new Node("Edinburgh", 100)
        ));

        graph.put("Dundee", Arrays.asList(
                new Node("Perth", 60)
        ));

        graph.put("Glasgow", Arrays.asList(
                new Node("Stirling", 50),
                new Node("Edinburgh", 70)
        ));
    }

    public void dijkstra(String start, String end) {

        Map<String, Integer> distances = new HashMap<>();
        PriorityQueue<Node> pq = new PriorityQueue<>();

        for (String city : graph.keySet()) {
            distances.put(city, Integer.MAX_VALUE);
        }

        distances.put(start, 0);
        pq.add(new Node(start, 0));

        while (!pq.isEmpty()) {

            Node current = pq.poll();

            for (Node neighbor : graph.get(current.city)) {

                int newDist =
                        distances.get(current.city) + neighbor.distance;

                if (newDist < distances.get(neighbor.city)) {

                    distances.put(neighbor.city, newDist);
                    pq.add(new Node(neighbor.city, newDist));
                }
            }
        }

        System.out.println("Shortest distance from "
                + start + " to " + end + " = "
                + distances.get(end));
    }

    public static void main(String[] args) {

        DijkstraExample d = new DijkstraExample();

        d.dijkstra("Edinburgh", "Dundee");
    }
}