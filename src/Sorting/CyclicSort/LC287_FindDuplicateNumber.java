package Sorting.CyclicSort;

public class LC287_FindDuplicateNumber {
    public int findDuplicate(int[] arr) {
        int n = arr.length;
        int i = 0;

        // Step 1: Cyclic Sort
        while (i < n) {
            int correctIdx = arr[i] - 1;
            if (arr[i] != arr[correctIdx]) {    // If current element is not at its correct position AND its correct position doesn't contain the same value, then swap.
                int temp = arr[i];
                arr[i] = arr[correctIdx];
                arr[correctIdx] = temp;
            } else i++;     // Element is already at correct position OR duplicate is present at its correct position.
        }
        // Step 2: Find duplicate
        for (i = 0; i < n; i++) {
            if (arr[i] != i + 1) return arr[i];
        }
        return -1;
    }
}

// TC: O(n), SC: O(1)