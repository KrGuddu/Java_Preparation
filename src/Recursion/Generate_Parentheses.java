//Important questions for interview
/*
Time Complexity: O(n × Cₙ)
Auxiliary Space: O(n²)
Output Space   : O(n × Cₙ)

Note: If we use StringBuilder with backtracking (append() and deleteCharAt()), auxiliary space becomes O(n) instead of O(n²), excluding the output list.
Our current solution is logically correct.
 */

package Recursion;
import java.util.ArrayList;
import java.util.List;

public class Generate_Parentheses {
    public void generate(int n, int l, int r, String s, List<String> ans){
        if(r==n){       //base case  //or:  s.length() == 2*n     //Ham n tak pahuch gaye hai menas mujhe valid paranthesis mil chuka hai so ans me string s ko add karke return kar denge.
            ans.add(s);
            return;
        }
        if(l < n) generate(n, l+1, r, s+"(", ans);      //jab tak left bracket n ke equal na ho jaye tabtak kam krte rho.
        if(r < l) generate(n, l, r+1, s+")", ans);      //jaba tak no. of right bracket, left bracket se bahar na nikal jaye tab tak kam karte rho.
    }

    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        generate(n,0,0,"",ans);
        System.out.println(ans);
        return ans;
    }
}



/*
- Total possible valid combinations = Catalan Number.
- Formula: C_n = (2n)! / (n+1)! * n!
- Each combination contains n opening and n closing parentheses.
Ex:
n=1	=> 1
n=2	=> 2
n=3	=> 5
n=4	=> 14
n=5	=> 42
n=6	=> 132
 */