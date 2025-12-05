import java.util.*;

public class Graph {
    private Map<Integer, List<Integer>> adjacencyList;

    public Graph() {
        adjacencyList = new HashMap<>();
    }

    public void addNode(int v) {
        // Add node if missing
        adjacencyList.putIfAbsent(v, new ArrayList<>());

        // Connect new node with all existing nodes (fully connected graph)
        for (int node : adjacencyList.keySet()) {
            if (node != v) {
                addEdgeInternal(node, v);
            }
        }
    }

    // Internal function to avoid recursion while adding edges
    private void addEdgeInternal(int u, int v) {
        if (!adjacencyList.get(u).contains(v))
            adjacencyList.get(u).add(v);
        if (!adjacencyList.get(v).contains(u))
            adjacencyList.get(v).add(u);
    }

    public void addEdge(int u, int v) {
        adjacencyList.putIfAbsent(u, new ArrayList<>());
        adjacencyList.putIfAbsent(v, new ArrayList<>());
        addEdgeInternal(u, v);
    }

    public void printGraph() {
        for (int v : adjacencyList.keySet()) {
            System.out.println(v + " -> " + adjacencyList.get(v));
        }
    }

    public boolean isConnected(int v, int u) {
        return adjacencyList.containsKey(v) && adjacencyList.get(v).contains(u);
    }

    // FIXED removeEdge
    public void removeEdge(int v, int u) {
        if (adjacencyList.containsKey(v)) {
            adjacencyList.get(v).remove(Integer.valueOf(u));
        }
        if (adjacencyList.containsKey(u)) {
            adjacencyList.get(u).remove(Integer.valueOf(v));
        }
    }

    // FIXED edge count (undirected means count/2)
    public int countOfEdges() {
        int count = 0;
        for (int node : adjacencyList.keySet()) {
            count += adjacencyList.get(node).size();
        }
        return count / 2;
    }
    //count of nodes
    public int countOfNodes() {
        return adjacencyList.size();
    }
    //count of Adjacents
    public void countOfAdj(){
        int count=0;
        for(int v:adjacencyList.keySet()){
            count+=adjacencyList.get(v).size();
            System.out.println(v+" "+count);
        }
        return;
    }

    public static void main(String[] args) {
        Graph graph = new Graph();
        graph.addNode(1);
        graph.addNode(2);
        graph.addNode(3);
        graph.addNode(4);
        graph.addNode(5);

        graph.printGraph();

        System.out.println("Total Edges: " + graph.countOfEdges());
        System.out.println("Is 6 connected to 3? " + graph.isConnected(6, 3));
        System.out.println("Total Nodes: " + graph.countOfNodes());
        graph.countOfAdj();
    }
}
