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

        while (i < n) {
            if (arr[i] < n && arr[i] != arr[arr[i]]) {
                int idx = arr[i];

                int temp = arr[i];
                arr[i] = arr[idx];
                arr[idx] = temp;
            }
            else i++;
        }
        for (i = 0; i < n; i++) {
            if (arr[i] != i) return i;
        }
        return n;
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