//Note: pre ka right kavi nhi hota. means agar kisi node ka koe predecessor hai to uska righ kavi v exist nhi karega.
package BST;
import java.util.ArrayList;

public class InorderTraversal_ByMorrisTraversal {
    //By using Morris Traversal =>The Best      [TC: O(n), AS: O(1)]
    public ArrayList<Integer> inOrder(Node root) { // Morris
        ArrayList<Integer> ans = new ArrayList<>();
        Node curr = root;

        while(curr != null){
            if(curr.left != null){
                // find predecessor(pred) and do work
                Node pred = curr.left;
                while(pred.right != null && pred.right != curr)
                    pred = pred.right;      //ye farzi/dummy connection bana dega
                if(pred.right == null){ // link
                    pred.right = curr;
                    curr = curr.left;
                }
                else{ // pred.right = curr // Unlink & Print
                    pred.right = null;
                    ans.add(curr.data);
                    curr = curr.right;
                }
            }
            else{
                ans.add(curr.data);
                curr = curr.right;
            }
        }
        return ans;
    }
}
