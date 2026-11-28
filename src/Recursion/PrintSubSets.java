//Approach: Pick / Skip (Recursion + Backtracking)

package Recursion;

public class PrintSubSets {
    public static void main(String[] args) {
        String s = "abc";
        subsets("", s, 0);
    }
    private static void subsets(String ans, String s, int idx){
        if(idx==s.length()){        //Base case     //agar index string ki length se bahar nikal jaye to tab wahi par loop terminate kar do, usse pahle ans ko print kar do.
            System.out.print(ans + " ");
            return;
        }
        char ch = s.charAt(idx);
        subsets(ans+ch, s, idx+1);      //for pick
        subsets(ans, s, idx+1);             //for skip
    }
}
