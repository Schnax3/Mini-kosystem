package dev.sample.core;

import java.util.*;

/** Dijkstra-Algorithmus für kürzeste Wege. */
public class Graph {
    private final Map<String, Map<String, Integer>> adj = new HashMap<>();

    public void addEdge(String from, String to, int weight) {
        adj.computeIfAbsent(from, k -> new HashMap<>()).put(to, weight);
        adj.computeIfAbsent(to, k -> new HashMap<>());
    }

    public List<String> shortestPath(String src, String dst) {
        Map<String, Integer> dist = new HashMap<>();
        Map<String, String> prev = new HashMap<>();
        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(dist::get));

        for (String v : adj.keySet()) {
            dist.put(v, v.equals(src) ? 0 : Integer.MAX_VALUE);
        }
        pq.add(src);

        while (!pq.isEmpty()) {
            String u = pq.poll();
            if (u.equals(dst)) break;
            for (var e : adj.getOrDefault(u, Map.of()).entrySet()) {
                String v = e.getKey();
                int w = e.getValue();
                int du = dist.get(u);
                int alt = (du == Integer.MAX_VALUE) ? Integer.MAX_VALUE : du + w;
                if (alt < dist.getOrDefault(v, Integer.MAX_VALUE)) {
                    dist.put(v, alt);
                    prev.put(v, u);
                    pq.remove(v);
                    pq.add(v);
                }
            }
        }

        LinkedList<String> path = new LinkedList<>();
        String cur = dst;
        if (!prev.containsKey(cur) && !cur.equals(src)) return List.of();
        path.addFirst(cur);
        while (prev.containsKey(cur)) {
            cur = prev.get(cur);
            path.addFirst(cur);
        }
        return path;
    }
}
