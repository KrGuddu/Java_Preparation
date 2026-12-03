//if arr= [4,3,2,7,8,2,3,1]     =>missing + duplicate number    =>missing number ki jagah duplicate le liya hai

package Sorting.CyclicSort;
import java.util.ArrayList;
import java.util.List;

public class Numbers_Disappeared_In_Array {
    public List<Integer> findDisappearedNumbers(int[] arr) {
        List<Integer> ans = new ArrayList<>();                      // List to store all missing numbers.
        int n = arr.length;                                         // Elements range: 1 to n
        int i=0;
        // Step 1: Cyclic Sort => Place every element at its correct index. Example: Number 3 should be at index 2.
        while(i<n){
            int rightIdx = arr[i] - 1;                              //Here, rightIdx means correct index    // Calculate the correct index of current element.
            // Condition 1: (arr[i] == i+1) : Check whether current element is already at its correct position.
            // Example: arr[2] = 3, so 3 == 2+1.

            // Condition 2: (arr[rightIdx] == arr[i]) : Check whether the correct position already contains the same number.
            // This condition prevents unnecessary swapping and infinite loops due to duplicate elements.

            if(arr[i] == i+1 || arr[rightIdx] == arr[i]) i++;       // Current element is already placed correctly OR its correct position contains a duplicate. Move to the next index.
            else swap(arr,i,rightIdx);                              // Element is not at its correct position. Swap it with the element at its correct index.
                                                                    //Note: Do not increment i after swapping. The new element at index i also needs checking.
        }
        // Step 2: Find all missing numbers. After Cyclic Sort, each index(i) should contain i+1.
        for(i=0;i<n;i++){
            if(arr[i] != i+1) ans.add(i+1);                         // If actual value doesn't match expected value, then the number (i+1) is missing. So, Store the missing number in the answer list.
        }
        return ans;                                                 // Return all missing numbers.
    }

    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
