import java.util.HashSet;

public class hashtask7 {
    public static void main(String[] args) {
        String str="mississippi";
        HashSet<Character>set=new HashSet<>();
        for(int i=0;i<str.length();i++){
            set.add(str.charAt(i));
        }
        System.out.println(set);
    }
}
