/* This is known as Euler's tour tree    =>This is usefull for Binary Tree Data Structure
TC: O(2ⁿ)	 => Two recursive calls per function
AS: O(n)   => Maximum recursion stack depth

Key takeaway:
- PRE = Before first recursive call.
- IN = After first recursive call, before second.
- POST = After second recursive call.

This concept is particularly useful for understanding Binary Tree traversals:
- PRE → Preorder Traversal (Root, Left, Right)
- IN → Inorder Traversal (Left, Root, Right)
- POST → Postorder Traversal (Left, Right, Root)

The same idea is used in recursive tree problems and DFS.
*/

package Recursion;

public class PreInPost {
    public static void main(String[] args) {
//        pip(1);     //o/p: 1 1 1
//        pip(2);     //o/p: 2 1 1 1 2 1 1 1 2
        pip(3);     //o/p: 3 2 1 1 1 2 1 1 1 2 3 2 1 1 1 2 1 1 1 2 3
    }
    public static void pip(int n){
        if(n==0) return;                //return sirf particular/current statement ko hi terminate karta hai, baki sare code ka kam karta hai.
        System.out.print(n + " ");      //pre: call se pahle kam
        pip(n-1);
        System.out.print(n + " ");      //In: do call ke bich ka kam
        pip(n-1);
        System.out.print(n + " ");      //post: call ke baad ka kam
    }
}


/* Dry run: n = 2
Step 1: First call — PRE (pip(2))
sout(2)       => 2                 // PRE of pip(2)

pip(1)
    sout(1)   => 1                 // PRE of pip(1)
    pip(0)    => return
    sout(1)   => 1                 // IN of pip(1)
    pip(0)    => return
    sout(1)   => 1                 // POST of pip(1)

sout(2)       => 2                 // IN of pip(2)

O/P: 2 1 1 1 2
Notice: pip(1) completes all its PRE, IN and POST operations before returning to pip(2).

Step 2: Second call — POST subtree (pip(2))
pip(1)
    sout(1)   => 1                 // PRE
    pip(0)    => return
    sout(1)   => 1                 // IN
    pip(0)    => return
    sout(1)   => 1                 // POST

sout(2)       => 2                 // POST of pip(2)

O/P: 1 1 1 2

Final output pip(2): 2 1 1 1 2 1 1 1 2
Total numbers: 9


# Remember this execution order
pip(2)
  PRE  → 2

  pip(1)
    PRE  → 1
    IN   → 1
    POST → 1

  IN   → 2

  pip(1)
    PRE  → 1
    IN   → 1
    POST → 1

  POST → 2


Golden rule: Never jump directly from one recursive call to the next. First completely finish the current recursive call, return to its parent, and execute the next statement.
 */

/*
When pip(1) executes:
pip(1)
  |
  |-- PRE  → print 1
  |
  |-- pip(0)
  |     |
  |     └── return
  |
  |-- IN   → print 1
  |
  |-- pip(0)
  |     |
  |     └── return
  |
  └-- POST → print 1

Important correction: return terminates the current function call, not the entire program. Once pip(0) returns, execution resumes in its calling function at the next statement.
 */