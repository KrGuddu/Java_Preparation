//2nd method: By Morris Traversal

package BST;
import java.util.ArrayList;

public class CheckForBST_ByMorrisTraversal {
    public boolean isBST(Node root) {
        ArrayList<Integer> ans = new ArrayList<>();
        Node curr = root;
        int prev = 0;           //becuse 1 ≤ Node.data ≤ 109

        while(curr != null){
            if(curr.left != null){
                // find predecessor(pred) and do work
                Node pred = curr.left;
                while(pred.right != null && pred.right != curr)
                    pred = pred.right;
                if(pred.right == null){ // link
                    pred.right = curr;
                    curr = curr.left;
                }
                else{ // pred.right = curr // Unlink & Print
                    pred.right = null;
                    if(curr.data <= prev) return false;
                    prev = curr.data;
                    curr = curr.right;
                }
            }
            else{
                if(curr.data <= prev) return false;
                prev = curr.data;
                curr = curr.right;
            }
        }
        return true;
    }
}
