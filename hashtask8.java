import java.util.HashMap;
import java.util.HashSet;

public class hashtask8 {
    public static void main(String[] args) {
        String str="mississippi";
        HashMap<Character,Integer>map=new HashMap<>();
        for(char i:str.toCharArray()){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for(char i:map.keySet()){
            System.out.println(i+"="+map.get(i));
        }
    }
}
