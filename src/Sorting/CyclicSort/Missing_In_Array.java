package Sorting.CyclicSort;

public class Missing_In_Array {
    /* 2nd method: Using Cyclic Sort     [TC: O(n), TC: O(1)]
       It Modifies input array
       Integer overflow risk is low    */
    int missingNum(int arr[]) {
        int n=1 + arr.length;       //1 to n
        int i=0;        //For index starting from 0
        while(i<arr.length){
            if(arr[i] == i+1 || arr[i]==n) i++;
            else{
                int idx = arr[i]-1;
                swap(arr, i, idx);
            }
        }
        for (i=0; i<arr.length; i++){       //This loop are run after while loop and used to check is all elements are sorted or not. if all elements are sorted then fine, if not sorted then the unsorted element are the missing number of the array.
            if(arr[i] != i+1) return i+1;
        }
        return n;
    }
    private void swap(int[] arr, int i, int idx){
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