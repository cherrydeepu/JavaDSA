import java.util.*;
public class StringGraph {
    private Map<String, List<String>> graph = new HashMap<>();
    public void addString(String actor, List<String> connections) {
        graph.put(actor, new ArrayList<>(connections));
    }
    public void printGraph() {
        for (String actor : graph.keySet()) {
            System.out.println(actor + " -> " + graph.get(actor));
        }
    }
    public int countNodes() {
        return graph.size();
    }
    public static void main(String[] args) {
        StringGraph sg = new StringGraph();
        sg.addString("Ram Charan", Arrays.asList("Jr.NTR", "Mahesh Babu", "Prabhas"));
        sg.addString("Jr.NTR", Arrays.asList("Ram Charan"));
        sg.addString("Prabhas", Arrays.asList("Ram Charan", "Allu Arjun"));
        sg.addString("Yash", Arrays.asList("Prabhas"));
        sg.addString("Allu Arjun", Arrays.asList("Mahesh Babu", "Vijay"));
        sg.addString("Vijay", Arrays.asList("Allu Arjun"));
        sg.printGraph();
        System.out.println("Total Nodes: " + sg.countNodes());
    }
}