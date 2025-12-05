import java.util.HashSet;

public class hashtask2 {
    public static void main(String args[]){
        int[] arr1 = {1, 9, 7, 6, 5, 3};
        int[] arr2 = {8, 5, 3, 2, 0, 0};

        // Step 1: Add all elements of arr1 to the set
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < arr1.length; i++) {
            set.add(arr1[i]);
        }

        // Step 2: Check for common elements in arr2
        System.out.println("Common elements are:");
        for (int i = 0; i < arr2.length; i++) {
            if (set.contains(arr2[i])) {
                System.out.println(arr2[i]);
                set.remove(arr2[i]); // avoid duplicates
            }
        }
    }
}
