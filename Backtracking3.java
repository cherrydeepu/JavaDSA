public class Backtracking3 {
    public static void findSubStrings(String str, int index, String current ){
        if(index==str.length()){
            System.out.println(current);
            return;
        }
        findSubStrings(str, index+1, current+str.charAt(index));
        findSubStrings(str, index+1, current);
    }
    public static void main(String[] args) {
        String str="abc";
        findSubStrings(str, 0, " ");
    }
}
