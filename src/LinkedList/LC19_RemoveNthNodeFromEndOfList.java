///* Problem: Linked List ke end se Nth node delete karna hai.
//Example:
//Input:
//1 -> 2 -> 3 -> 4 -> 5 -> null
//n = 2
//
//Output:
//1 -> 2 -> 3 -> 5 -> null
//
//End se counting:
//5 = 1st node from end
//4 = 2nd node from end  <-- DELETE
//3 = 3rd node from end
//2 = 4th node from end
//1 = 5th node from end
// */
//
//package LinkedList;
//public class ListNode {
//     int val;
//     ListNode next;
//     ListNode() {}
//     ListNode(int val) { this.val = val; }
//     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
//}
//
//public class LC19_RemoveNthNodeFromEndOfList {
//    public ListNode removeNthFromEnd(ListNode head, int n) {
//        /* Mistake in this code
//           Code	                    Problem
//        1. return -1	            Return type ListNode hai, -1 invalid hai
//        2. slow = head	            Target node mil jayega, lekin uska previous node nahi milega
//        3. while(fast != null)	    Iske baad slow target node par hoga, previous node par nahi
//        4. return head	            Node delete hi nahi ho raha
//
//        Solution: Dummy Node use karenge, jisse slow target node ke previous node par rukega.
//         */
//        // ListNode slow = head;
//        // ListNode fast = head;
//
//        // for(int i=1; i<=n; i++){
//        //     if(fast == null) return -1;
//        //     fast = fast.next;
//        // }
//        // while(fast != null){
//        //     slow = slow.next;
//        //     fast = fast.next;
//        // }
//        // return head;
//
//
//        //Correct approach: Dummy + Slow & Fast Pointer     [TC: O(n), SC: O(1) ]
//        ListNode dummy = new ListNode(0, head);
//        ListNode slow = dummy;
//        ListNode fast = dummy;
//
//        for(int i = 0; i <= n; i++) {   // Move fast n+1 steps
//            fast = fast.next;
//        }
//        while(fast != null) {   // Move both pointers
//            slow = slow.next;
//            fast = fast.next;
//        }
//        slow.next = slow.next.next;     // Delete Nth node from end
//        return dummy.next;
//    }
//}
//
///*
//Visual Dry Run
//Input:
//1 -> 2 -> 3 -> 4 -> 5 -> null
//
//n = 2
//
//
//Step 1: Create Dummy Node
//dummy
//  |
//  v
//  0 -> 1 -> 2 -> 3 -> 4 -> 5 -> null
//  ^
//  |
//slow, fast
//
//
//Dummy node original head se pehle add kiya hai.
//
//Step 2: Move Fast Pointer n+1 steps
//for(int i = 0; i <= n; i++) {
//    fast = fast.next;
//}
//
//
//Since n = 2, fast 3 steps move karega.
//Iteration	Fast position
//Initial	Dummy (0)
//1	1
//2	2
//3	3
//
//After loop:
//slow                  fast
//  |                     |
//  v                     v
//  0 -> 1 -> 2 -> 3 -> 4 -> 5 -> null
//
//
//Step 3: Move Both Pointers
//while(fast != null) {
//    slow = slow.next;
//    fast = fast.next;
//}
// */
//
//
///* Visual dry run:
//    Initial:
//                slow                  fast
//                  |                     |
//                  v                     v
//                  0 -> 1 -> 2 -> 3 -> 4 -> 5 -> null
//
//
//    Iteration 1:
//                       slow                  fast
//                         |                     |
//                         v                     v
//                  0 -> 1 -> 2 -> 3 -> 4 -> 5 -> null
//
//    Iteration 2:
//                              slow                  fast
//                                |                     |
//                                v                     v
//                  0 -> 1 -> 2 -> 3 -> 4 -> 5 -> null
//
//    Iteration 3:
//                                   slow                  fast
//                                     |                     |
//                                     v                     v
//                  0 -> 1 -> 2 -> 3 -> 4 -> 5 -> null
//
//
//    Loop terminated because fast == null.
//
//    slow = 3
//    slow.next = 4  (Target node)
//
//    Step 4: Delete Node 4
//
//    slow.next = slow.next.next;
//
//    Before:
//                  slow
//                    |
//                    v
//      0 -> 1 -> 2 -> 3 -> 4 -> 5 -> null
//                              ^
//                              |
//                          Target
//
//    After:
//                  slow
//                    |
//                    v
//      0 -> 1 -> 2 -> 3 --------> 5 -> null
//
//    Final Linked List:
//    1 -> 2 -> 3 -> 5 -> null
//*/
