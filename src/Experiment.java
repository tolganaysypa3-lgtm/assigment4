public class Experiment {

    // Run BFS and DFS
    public void runTraversals(Graph g) {

        System.out.println("\n==============================");
        System.out.println("Graph Size: " + g.getSize());
        System.out.println("==============================");

        // BFS Time
        long bfsStart = System.nanoTime();

        g.bfs(0);

        long bfsEnd = System.nanoTime();

        long bfsTime = bfsEnd - bfsStart;

        // DFS Time
        long dfsStart = System.nanoTime();

        g.dfs(0);

        long dfsEnd = System.nanoTime();

        long dfsTime = dfsEnd - dfsStart;

        System.out.println("BFS Execution Time: " + bfsTime + " ns");
        System.out.println("DFS Execution Time: " + dfsTime + " ns");
    }

    public void runMultipleTests() {

        Graph smallGraph = createGraph(10);
        Graph mediumGraph = createGraph(30);
        Graph largeGraph = createGraph(100);

        System.out.println("\nSMALL GRAPH");
        smallGraph.printGraph();
        runTraversals(smallGraph);

        System.out.println("\nMEDIUM GRAPH");
        runTraversals(mediumGraph);

        System.out.println("\nLARGE GRAPH");
        runTraversals(largeGraph);
    }

    // Create sample graph
    private Graph createGraph(int size) {

        Graph graph = new Graph();

        // Add vertices
        for (int i = 0; i < size; i++) {
            graph.addVertex(new Vertex(i));
        }

        // Add edges
        for (int i = 0; i < size - 1; i++) {
            graph.addEdge(i, i + 1);

            // Additional edges
            if (i + 2 < size) {
                graph.addEdge(i, i + 2);
            }
        }

        return graph;
    }

    public void printResults() {
        System.out.println("\nExperiments completed successfully.");
    }
}