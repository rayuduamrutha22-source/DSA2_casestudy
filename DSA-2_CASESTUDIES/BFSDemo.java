import java.util.*;

public class BFSDemo {

    public static void main(String args[]) {

        Map<String, List<String>> graph = new HashMap<>();

        graph.put("A", Arrays.asList("B", "C"));
        graph.put("B", Arrays.asList("D", "E"));
        graph.put("C", Arrays.asList("E", "F"));
        graph.put("D", Arrays.asList("G"));
        graph.put("E", Arrays.asList("G", "H"));
        graph.put("F", Arrays.asList("H", "I"));
        graph.put("G", new ArrayList<>());
        graph.put("H", new ArrayList<>());
        graph.put("I", new ArrayList<>());

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.add("A");
        visited.add("A");

        System.out.println("BFS Traversal");

        while (!queue.isEmpty()) {

            String node = queue.poll();
            System.out.print(node + " ");

            for (String next : graph.get(node)) {

                if (!visited.contains(next)) {
                    visited.add(next);
                    queue.add(next);
                }
            }
        }
    }
}

