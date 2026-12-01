package BST;

public class DeleteFromBST {
    public Node delNode(Node root, int target) {
        //Wrong code: this is not correct for all nodes this is only correct for 0 child nodes
        // if(root.data > target){     //go left
        //     root.left = delNode(root.left, target);
        // }
        // else if(root.data< target) { // go right
        //     root.right = delNode(root.right, target);
        // }
        // else{ // MIL GAYA
        //     return null;
        // }
        // return root;


        //Correct code
        if(root==null) return null;
        if(root.data > target)          // go left
            root.left = delNode(root.left,target);
        else if(root.data < target)     // go right
            root.right = delNode(root.right,target);
        else{   // root.data == target
            // Case 1 (Leaf Node)
            if(root.left==null && root.right==null) return null;

            // Case 2 (1 child node)
            if(root.left==null) return root.right;
            if(root.right==null) return root.left;

            // Case 3 (2 Child Nodes)
            Node pred = root.left;
            while(pred.right!=null) pred = pred.right;
            root.left = delNode(root.left, pred.data);
            pred.left = root.left;
            pred.right = root.right;
            return pred;

            //we can also use succ instead of pred but don't forgat to go right instead of left.    =>This is useful when gfg complier give TLE error but both code is perfect
            // Node succ = root.right;
            // while(succ.left!=null) succ = succ.left;
            // root.right = delNode(root.right,succ.data);
            // succ.left = root.left;
            // succ.right = root.right;
            // return succ;
        }
        return root;
    }
}
