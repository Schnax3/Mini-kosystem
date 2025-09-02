package dev.sample.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class GraphTest {
    @Test
    void shortest_path_basic() {
        Graph g = new Graph();
        g.addEdge("A", "B", 1);
        g.addEdge("B", "C", 2);
        g.addEdge("A", "C", 10);
        List<String> path = g.shortestPath("A", "C");
        assertEquals(List.of("A", "B", "C"), path);
    }
}
