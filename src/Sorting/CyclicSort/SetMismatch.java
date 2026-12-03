package Sorting.CyclicSort;

public class SetMismatch {
    public int[] findErrorNums(int[] arr) {
        int n = arr.length;
        int i = 0;

        // Step 1: Cyclic Sort
        while (i < n) {
            int correctIdx = arr[i] - 1;    // Calculate correct index of current element.
            // If current element is not at its correct position AND its correct position doesn't contain the same value, then swap.
            if (arr[i] != arr[correctIdx]) {
                int temp = arr[i];
                arr[i] = arr[correctIdx];
                arr[correctIdx] = temp;

            } else i++;    // Element is already at correct position OR duplicate is present at its correct position.
        }

        // Step 2: Find duplicate and missing number.
        for (i = 0; i < n; i++) {
            if (arr[i] != i + 1) {
                return new int[]{arr[i], i + 1};    // arr[i] = duplicate number,   i + 1 = missing number
            }
        }
        return new int[0];
    }
}


// TC: O(n), SC: O(1)