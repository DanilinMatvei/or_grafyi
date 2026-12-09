

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class DAG<T> {
    private final List<Vertex<T>> vertices = new ArrayList<>();

    public Vertex<T> createVertex(T value) {
        Vertex<T> vertex = new Vertex<>(value);
        vertices.add(vertex);
        return vertex;
    }

    public void createEdge(Vertex<T> from, Vertex<T> to) {
        // Добавляем в список смежности только в одном направлении.
        from.getAdjacent().add(to);
    }

    public int path(Vertex<T> from, Vertex<T> to) {
        Map<Vertex<T>, Integer> distances = new HashMap<>();
        distances.put(from, 0);

        Queue<Vertex<T>> queue = new ArrayDeque<>();
        Set<Vertex<T>> visited = new HashSet<>();

        queue.add(from);
        visited.add(from);

        while (!queue.isEmpty()) {
            Vertex<T> current = queue.poll();

            if (current.equals(to)) {
                return distances.get(current);
            }

            for (Vertex<T> neighbor : current.getAdjacent()) {
                if (visited.contains(neighbor)) {
                    continue;
                }

                visited.add(neighbor);
                queue.add(neighbor);
                distances.put(neighbor, distances.get(current) + 1);
            }
        }

        return -1;
    }
}
