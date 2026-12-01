/*
leaf node is also a BST of BT
49.35  =>H.W.
1:4:00-1:5:00 => for notes & code
1:8:00 => Imp que hints
 */

package BST;

class Quad{
    int max;
    int min;
    int size;
    boolean isBST;
    Quad(int max, int min, int size, boolean isBST){
        this.max = max;
        this.min = min;
        this.size = size;
        this.isBST = isBST;
    }
}
public class LargestBSTSubtreeInBT {
    static int maxSize;
    public int largestBst(Node root) {
        maxSize = 0;
        helper(root);
        return maxSize;
    }
    public Quad helper(Node root){      //Quad is a return type
        if(root==null) return new Quad(Integer.MIN_VALUE,Integer.MAX_VALUE,0,true);
        Quad lst = helper(root.left);
        Quad rst = helper(root.right);
        int max = Math.max(root.data,Math.max(lst.max,rst.max));
        int min = Math.min(root.data,Math.min(lst.min,rst.min));
        int size = 1 + lst.size + rst.size;
        boolean isBST = lst.isBST && rst.isBST && (lst.max < root.data) && (rst.min > root.data);
        if(isBST) maxSize = Math.max(size,maxSize);
        return new Quad(max,min,size,isBST);
    }
}