package Sorting.CyclicSort;
import java.util.ArrayList;

public class Duplicates_In_Limited_Range_Array {
    public ArrayList<Integer> findDuplicates(int[] arr) {
        ArrayList<Integer> ans = new ArrayList<>();
        int n = arr.length; // 1 to n
        int i=0;
        while(i<n){
            int rightIdx = arr[i] - 1;
            if(arr[i] == i+1 || arr[rightIdx] == arr[i]) i++;
            else swap(arr,i,rightIdx);
        }
        for(i=0;i<n;i++){
            if(arr[i] != i+1) ans.add(arr[i]);      //Remember, in LC 448 added (i + 1)
        }
        return ans;
    }
    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}


//Note: cycle sort is mandatory in this problem (Best method). Without cycle sort can't solve in O(n) or O(1).