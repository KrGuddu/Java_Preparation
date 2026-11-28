//Approach: Pick / Skip (Recursion + Backtracking)

package Recursion;
import java.util.*;

public class Subsets {
    public List<List<Integer>> subsets(int[] arr) {
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> ans = new ArrayList<>();

        set(ans, arr, 0, list);
        return list;
    }
    private void set(List<Integer> ans, int[] arr, int idx, List<List<Integer>> list) {
        if (idx == arr.length) {
            list.add(new ArrayList<>(ans));
            return;
        }
        ans.add(arr[idx]);                         // Pick
        set(ans, arr, idx + 1, list);
        ans.remove(ans.size() - 1);         // Backtrack (remove picked element)
        set(ans, arr, idx + 1, list);        // Skip
    }
}


/* Dry Run
Input: arr = [1, 2]

Recursion tree (Pick / Skip)
P = Pick, S = Skip

                   []
                /      \
             P(1)      S(1)
              [1]        []
             /  \       /  \
         P(2)  S(2)  P(2)  S(2)
         [1,2]  [1]   [2]    []

o/p: [[], [1], [2], [1, 2]]

# Complexity Analysis
Let n = length of input array.

Complexity	        Value	    Reason
Time	            O(n × 2ⁿ)	2ⁿ subsets, each copied in up to O(n) time
Auxiliary Space	    O(n)	    Recursion stack + current subset
Output Space	    O(n × 2ⁿ)	Stores all subsets

# Important concepts to remember
Why new ArrayList<>(ans) instead of ans?
like:=> list.add(new ArrayList<>(ans));

Because ans is reused and modified during backtracking. We need a separate copy of each subset.

# Why ans.remove(ans.size() - 1)?
Because after exploring the Pick branch, we must undo that choice before exploring the Skip branch.

# For LeetCode 78, remember this pattern:
1. Pick the current element.
2. Make a recursive call.
3. Backtrack (remove the element).
4. Skip the current element.
5. Make another recursive call.

This Pick/Skip pattern is fundamental to recursion and backtracking problems.
 */