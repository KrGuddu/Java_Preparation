//Approach: Pick / Skip (Recursion + Backtracking)

package Recursion;
import java.util.ArrayList;

public class SubsetSums {
    public ArrayList<Integer> subsetSums(int[] arr) {
        ArrayList<Integer> al = new ArrayList<>();
        subSets(0, arr, 0, al);
        return al;
    }
    private void subSets(int sum, int[] arr, int idx, ArrayList<Integer> al) {
        if(idx==arr.length){
            al.add(sum);
            return;
        }
        subSets(sum+arr[idx], arr, idx+1, al);      //pick
        subSets(sum, arr, idx+1, al);               //skip
    }
}



/* Dry Run
Input: arr = [2, 3]
Recursion tree (Pick / Skip)
          sum = 0
         /       \
    Pick(2)      Skip(2)
      2              0
    /   \          /   \
Pick   Skip     Pick   Skip
  5      2        3      0

o/p: [5, 2, 3, 0]

Note: The order follows Pick first, then Skip.


# Complexity Analysis
Let n = number of elements in the array.

Complexity	        Value	Explanation
Time	            O(2ⁿ)	Every element has two choices: Pick or Skip.
Auxiliary Space	    O(n)	Recursion stack depth is n.
Output Space	    O(2ⁿ)	Stores all 2ⁿ subset sums.


# LC 78 vs GFG Subset Sums
Feature	            LC 78	                    GFG Subset Sums
Return type	        List<List<Integer>>	        ArrayList<Integer>
Store	            Every subset	            Every subset's sum
Current state	    List<Integer> ans	        int sum
Pick	            ans.add(arr[idx])	        sum + arr[idx]
Backtrack	        ans.remove(...)	            Not required
Skip	            No addition	                No addition

Important: In GFG Subset Sums, you don't need backtracking because sum is a primitive integer. Java passes its value to each recursive call, so modifying the sum in one branch does not affect the other branch.
My recommendation: Understand this difference. Both problems use the same Pick/Skip recursion pattern, but their state variables are different.
*/