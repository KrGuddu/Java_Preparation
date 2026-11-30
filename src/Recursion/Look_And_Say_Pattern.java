//This Approach: Immutable String concatenation.
//Use StringBuilder in this for better Time complexity

package Recursion;

public class Look_And_Say_Pattern {
//    public String countAndSay(int n) {
//        if(n==1) return "1";
//        String s = countAndSay(n-1);        //Tips: jab question me answer n mage to n-1 do.
//        String ans = "";            //Initially, resume String answer is empty.
//        int i=0, j=0;
//        while(j<s.length()){                    //Agar j sring ki length se chhota hai to loop ke under enter karo
//            if(s.charAt(i)==s.charAt(j)) j++;   //Agar i and j same position par hai to j++ kare.
//            else{                               //Otherwise(agar i and j dono ek dusre ke different position par ho to ye kam karo) j-i se string ke length/freq nikale and usse ans me store kare And i ki value ko v ans me store kare. then i ko uthakar j par le jaye.
//                int freq = j-i;
//                ans += freq;
//                ans += s.charAt(i);
//                i=j;                            // i ko j par le jao
//            }
//        }
//        int freq = j-i;                 //last bala group j++ ke karan terminate ho gya hoga to last bala ko v run karke dekho.
//        ans += freq;
//        ans += s.charAt(i);
//        return ans;
//    }


    //Aur, Agar last ke tino line nhi likhna hai to String me kux v add kar do like #, @ etc.
    public String countAndSay(int n) {
        if(n==1) return "1";
        String s = countAndSay(n-1) + "#";           //Tips: jab question me answer n mage to n-1 do.
        String ans = "";                                //Initially, resume String answer is empty.
        int i=0, j=0;
        while(j<s.length()){                           //Agar j sring ki length se chhota hai to loop ke under enter karo
            if(s.charAt(i)==s.charAt(j)) j++;          //Agar i and j equal stage par hai to j++ kare.
            else{                                      //Otherwise j-i se string ke length/freq nikale and usse ans me store kare And i ki value v ans me store kare. then i ko uthakar j par le jaye.
                int freq = j-i;
                ans += freq;
                ans += s.charAt(i);
                i=j;
            }
        }
        return ans;
    }
}


/*
Approach: String concatenation
TC: Exponential
Per-level processing: O(L^2)
Overall TC: O(∑ L(k)^2)             => Here, L represents the previous string's length.
SC: O(L(n)) peak auxiliary space
Here, L(n) is the length of the generated string at step n. It grows exponentially with n.


Better TC, SC:-
Approach: StringBuilder
Per-level processing: O(L)
Overall TC: O(∑ L(k))           => Here, L represents the previous string's length.
 */