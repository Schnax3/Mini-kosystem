package dev.sample.cli;

import picocli.CommandLine;
import dev.sample.core.CryptoUtils;
import dev.sample.core.Graph;

import java.util.List;
import java.util.concurrent.Callable;

@CommandLine.Command(name = "complicated-cli", mixinStandardHelpOptions = true,
        description = "Demo-CLI: Hashing & Graph (Dijkstra)")
public class Main implements Callable<Integer> {
    @CommandLine.Option(names = {"-i","--input"}, description = "Text für SHA-256")
    String input;

    @Override
    public Integer call() throws Exception {
        if (input != null) {
            System.out.println("sha256: " + CryptoUtils.sha256(input));
        }
        Graph g = new Graph();
        g.addEdge("A","B",1);
        g.addEdge("B","C",2);
        g.addEdge("A","C",10);
        List<String> path = g.shortestPath("A","C");
        System.out.println("Kürzester Pfad A->C: " + path);
        return 0;
    }

    public static void main(String[] args) {
        int exit = new CommandLine(new Main()).execute(args);
        System.exit(exit);
    }
}
