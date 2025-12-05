import java.util.*;
public class hashtask1{
    public static void main(String args[]){
        int[]arr={9,5,4,3,2,6,5,4,3,1};
        int target=9;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int temp=target-arr[i];
            if(map.containsKey(temp)){
                System.out.println(arr[i]+" "+temp);
                return;
            }
            map.put(arr[i],i);
        }
    }
    
}
