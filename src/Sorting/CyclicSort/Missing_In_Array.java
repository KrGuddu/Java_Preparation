package Sorting.CyclicSort;

public class Missing_In_Array {
    /* 2nd method: Using Cyclic Sort     [TC: O(n), TC: O(1)]
       It Modifies input array
       Integer overflow risk is low    */
    int missingNum(int arr[]) {
        int n = arr.length + 1;
        int i = 0;

        // Step 1: Cyclic Sort
        while (i < arr.length) {
            if (arr[i] == i + 1 || arr[i] == n) i++;    // Case 1: Element is already at correct index.
            else {                                      // Case 2: Element is n, whose correct index is outside the array.
                int idx = arr[i] - 1;                   // Calculate the correct index of current element.
                swap(arr, i, idx);                      // Place element at its correct position.
                                                        // Do not increment i (i.e.: i++) because the new element(it will get after swapping) at index i still needs to be checked.
            }
        }
        // Step 2: Find the missing number.
        for (i = 0; i < arr.length; i++) {
            if (arr[i] != i + 1) return i + 1;          // If actual element doesn't match expected element, then expected element is missing.
        }
        return n;                                       // If all positions are correct, last number is missing, so return it.
    }

    private void swap(int[] arr, int i, int idx) {
        int temp = arr[i];
        arr[i] = arr[idx];
        arr[idx] = temp;
    }


    /* 1st method: Using Sum Formula     [TC: O(n), TC: O(1)]       =>Best for this problem
       Not Modifies input array
       It has Integer overflow risk, but handled using long  */
    class Solution {
        int missingNum(int arr[]) {
            long n=arr.length +1;    //one element is missing so i'm adding 1
            long sum = n*(n+1)/2;    //Expected Sum
            long arrSum = 0;          //Actual Sum
            for(int ele : arr){
                arrSum += ele;
            }
            return (int)(sum - arrSum);

        }
    }

    // Missing number = Expected Sum - Actual Sum
}


/*
# Comparison Both Solutions
Criteria	            2nd: Cyclic Sort	    1st: Sum Formula
Time Complexity	        O(n)	                O(n)
Auxiliary Space	        O(1)	                O(1)
Modifies input array	Yes	                    No
Extra operations	    Swapping	            Addition
Integer overflow risk	Low	                    Yes, handled using long
Code simplicity	        Moderate	            Simple
Interview preference	Good	                Best for this problem


# When should you use which approach?
Situation	                        Recommended approach
Missing Number (1 to n)	            Sum Formula
Missing Number (0 to n)	            Sum Formula / XOR
Multiple missing numbers	        Cyclic Sort
Find duplicates	                    Cyclic Sort / HashSet
Find first missing positive	        Cyclic Sort
Array must not be modified	        Sum Formula / XOR
 */