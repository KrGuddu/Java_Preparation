package BST;

public class FlattenBTtoLL_ByMorris {
    //Using Morris Traversal    =>Best
    public static void flatten(Node root) {
        Node curr = root;
        while(curr!=null){
            if(curr.left!=null){ // pred nikal sakta hai
                Node pred = curr.left;
                while(pred.right!=null) pred = pred.right;

                pred.right = curr.right;
                curr.right = curr.left;
                curr.left = null;
                curr = curr.right;
            }
            else curr = curr.right;

            //Note: Agar if and else dono hi loop me same work h rhe hai to usse common mankar loop ke bar v likh skte hai like:
            // if(curr.left!=null){ // pred nikal sakta hai
            //     Node pred = curr.left;
            //     while(pred.right!=null) pred = pred.right;
            //     pred.right = curr.right;
            //     curr.right = curr.left;
            //     curr.left = null;
            // }
            // curr = curr.right;
        }
    }
}
