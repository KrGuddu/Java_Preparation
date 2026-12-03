package Sorting.CyclicSort;

public class Missing_Number_LC268 {
    /* 1st method: Using Sum Formula     [TC: O(n), SC: O(1)]       =>Best for this problem
       Not Modifies input array
       It has Integer overflow risk, but handled using long    */
    // public int missingNumber(int[] nums) {
    //     // int n = nums.length;
    //     // int xor = n;
    //     int xor = nums.length;

    //     for (int i = 0; i < nums.length; i++) {
    //         xor ^= i ^ nums[i];
    //     }
    //     return xor;
    // }


    /* 2nd method: Using Cyclic Sort     [TC: O(n), SC: O(1)]
       It Modifies input array
       Integer overflow risk is low */
    public int missingNumber(int[] arr) {
        int i = 0;
        int n = arr.length;

        // Step 1: Cyclic Sort: Har element ko uske correct index par place karna hai. Example: Number 2 should be at index 2.
        while (i < n) {
            // Condition 1: arr[i] < n
            // Check whether current element represents a valid index. Valid indexes: 0 to n-1.
            // Number n ka correct index array ke bahar hai, isliye usko skip karenge.

            // Condition 2: arr[i] != arr[arr[i]]
            // Check whether element is already at its correct position.
            // Agar dono equal hain, toh swap karne ki zarurat nahi hai.

            if (arr[i] < n && arr[i] != arr[arr[i]]) {
                // Current element ka correct index. [LC 268 mein number aur index same hote hain].
                int idx = arr[i];

                // Swap current element with its correct position.
                int temp = arr[i];
                arr[i] = arr[idx];
                arr[idx] = temp;
                // Important: Swap ke baad i++ nahi karenge. Kyunki current index par naya element aaya hai. Usko bhi correct position par place karna hai.
            }
            else i++;                       // Element already correct hai, ya element n hai (out of index range). Isliye next index par move karenge.
        }

        // Step 2: Find the missing number. Sorting ke baad har index par same number hona chahiye.
        for (i = 0; i < n; i++) {
            if (arr[i] != i) return i;      // Agar index aur element match nahi karte, toh current index hi missing number hai.
        }
        return n;                           // Agar saare elements correct positions par hain, toh last number n missing hai.
    }

}


/* Leetcode code little difference to gfg code
Your code handles the LeetCode 268 constraints:
- Array contains n distinct numbers.
- Numbers are in the range [0, n].
- Exactly one number is missing.

Your current implementation uses a slightly different indexing strategy: it places numbers 1 to n at indices 0 to n-1, while skipping 0.
This works because the missing number is either 0 or the first number that is not in its expected position.


Why this version for Leetcode?
- It follows the actual range [0, n].
- Number 0 goes to index 0.
- Number 1 goes to index 1.
- Number 2 goes to index 2.
- Number n is skipped because index n does not exist.
Both implementations have O(n) time and O(1) auxiliary space.

In GFG say: When use Sum formula: Missing Number (1 to n) or (0 to n) (1 to n-1)
This is slightly confusing. Use this instead:

Approach	    When to use
Sum Formula	    One missing number from a known continuous range
XOR	            One missing number; avoids multiplication and sum overflow
Cyclic Sort	    Multiple missing numbers, duplicates, first missing positive
HashSet	        When simplicity matters more than O(1) space


# Que: What does xor ^= i ^ nums[i] mean?
This is a shorthand (compound assignment) operator in Java.
xor ^= i ^ nums[i];

Is equivalent to:
xor = xor ^ i ^ nums[i];

Here, ^ is the Bitwise XOR operator, not power.

XOR rules:
A	B	A^B
0	0	0
0	1	1
1	0	1
1	1	0

Important properties:
a ^ a = 0;
a ^ 0 = a;
a ^ b ^ a = b;

Why are we using XOR here?
Consider:
nums = [3, 0, 1]

Expected numbers: 0, 1, 2, 3

Code:
int xor = nums.length;  // 3
for (int i = 0; i < nums.length; i++) {
    xor ^= i ^ nums[i];
}


Visual dry run:
Iteration	i	    nums[i]	XOR operation	        xor
Initial	    -	        -	    3	                3
1	        0	        3	    3 ^ 0 ^ 3	        0
2	        1	        0	    0 ^ 1 ^ 0	        1
3	        2	        1	    1 ^ 2 ^ 1	        2

Answer = 2
Every number occurring twice cancels out, leaving only the missing number.


# Que: Can we write i < xor?
Ans: No.
You might be thinking of replacing [i < nums.length] with [i < xor]
That would be incorrect because xor changes in every iteration.

The loop must run exactly nums.length times, so use: i < nums.length


# Que: Why initialize xor = n instead of xor = 0?
Both approaches are valid, but initialization changes how we write the loop.

Method 1:
int xor = n;
for (int i = 0; i < n; i++) {
    xor ^= i ^ nums[i];
}


Method 2:
int xor = 0;
for (int i = 0; i <= n; i++) {
    xor ^= i;
}
for (int num : nums) {
    xor ^= num;
}


Both return the same answer.
The first method is shorter because it initializes XOR with n, which is the last number in the expected range.
My recommendation: Use Method 1. Understand the cancellation property rather than memorizing the XOR expression.
 */