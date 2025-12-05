import java.util.HashSet;

public class hashtak5 {
    public static void main(String[] args) {
        int arr[]={1,3,2,4,5,5,4,3,2,3,1};
        HashSet<Integer>set=new HashSet<>();
        for(int i:arr){
            set.add(i);
        }
        System.out.println(set.size());
    }
}
