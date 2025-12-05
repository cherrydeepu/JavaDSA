import java.util.*;

public class StringGraph1 {
    private Map<String, Set<String>> connections = new HashMap<>();

    // Add hero to the network
    public void addHero(String hero){
        connections.putIfAbsent(hero, new HashSet<>());
    }

    // Add connection between two heroes (undirected)
    public void addConnection(String hero1, String hero2){
        addHero(hero1);
        addHero(hero2);
        connections.get(hero1).add(hero2);
        connections.get(hero2).add(hero1);
    }

    // Display the network
    public void showNetwork(){
        System.out.println("Movie Heroes Fan Networks:");
        for(String hero : connections.keySet()){
            List<String> neighbors = new ArrayList<>(connections.get(hero));
            Collections.sort(neighbors); // Sort for readability
            System.out.println(hero + " -> " + neighbors);
        }
    }

    // Check if two heroes are connected (DFS)
    public boolean areConnected(String h1, String h2){
        if(!connections.containsKey(h1) || !connections.containsKey(h2)) return false;
        Set<String> visited = new HashSet<>();
        return dfs(h1, h2, visited);
    }

    private boolean dfs(String current, String target, Set<String> visited){
        if(current.equals(target)) return true;
        visited.add(current);
        for(String neighbor : connections.get(current)){
            if(!visited.contains(neighbor)){
                if(dfs(neighbor, target, visited)) return true;
            }
        }
        return false;
    }

    public static void main(String[] args){
        StringGraph1 sg = new StringGraph1();

        sg.addConnection("Superman", "Batman");
        sg.addConnection("Batman", "WonderWoman");
        sg.addConnection("IronMan", "CaptainAmerica");
        sg.addConnection("Superman", "WonderWoman");

        sg.showNetwork();

        System.out.println("Are Superman and WonderWoman connected? " + sg.areConnected("Superman", "WonderWoman"));
        System.out.println("Are Superman and IronMan connected? " + sg.areConnected("Superman", "IronMan"));
    }
}
