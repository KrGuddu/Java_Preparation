package Sorting.MergeSort;

public class ReversePairs {
    //Brute force approach [TC: O(n²), SC: O(1)]
    //This can give TLE for large inputs, So use Merge Sort to Optimize this code.
//    public int reversePairs(int[] nums) {
//        int n = nums.length;
//        int count = 0;
//        for(int i = 0; i < n; i++) {
//            for(int j = i + 1; j < n; j++) {
//                if(nums[i] > 2 * nums[j]) count++;
//            }
//        }
//        return count;
//    }


    /* Optimized approach: Modified Merge Sort + Divide & Conquer    [TC: O(nlog n), SC: O(n)]
        Optimization: Merge Sort divides the array into two sorted halves. Once both halves are sorted, we can count reverse pairs efficiently using two pointers.
        We use three steps:
        1. Divide the array into two halves.
        2. Count reverse pairs between the two sorted halves.
        3. Merge both halves into a single sorted array.

        The important observation:
        Suppose the two sorted halves are:
        Left  = [1, 2, 3]
        Right = [1, 3]

        We need to find: Left[i] > 2 * Right[j]
        Because both halves are sorted, we can use two pointers.
    */
    public int reversePairs(int[] nums) {
        return mergeSort(nums, 0, nums.length - 1);
    }
    public int mergeSort(int[] nums, int left, int right) {
        if (left >= right) return 0;
        int mid = left + (right - left) / 2;

        // Divide into two halves
        int count = mergeSort(nums, left, mid);
        count += mergeSort(nums, mid + 1, right);

        // Count reverse pairs between both halves
        count += countPairs(nums, left, mid, right);

        // Merge both sorted halves
        merge(nums, left, mid, right);

        return count;
    }
    public int countPairs(int[] nums, int left, int mid, int right) {
        int j = mid + 1;
        int count = 0;
        for (int i = left; i <= mid; i++) {
            while (j <= right && (long)nums[i] > 2L * nums[j]) j++; //We use (long) nums[i] and 2L * nums[j] to avoid integer overflow when multiplying by 2.
            count += j - (mid + 1);
        }
        return count;
    }
    public void merge(int[] nums, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];

        int i = left;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= right) {
            if (nums[i] <= nums[j]) temp[k++] = nums[i++];
            else temp[k++] = nums[j++];
        }
        while (i <= mid) temp[k++] = nums[i++];
        while (j <= right) temp[k++] = nums[j++];

        for (int x = 0; x < temp.length; x++) {
            nums[left + x] = temp[x];
        }
    }
}


/*
Understand the problem
You are given an integer array nums. Count the number of reverse pairs (i, j) such that:
i<j and nums[i] > 2*nums[j]

In simple words:
- i must be before j.
- The left element must be strictly greater than twice the right element.
- Count all such pairs.

Example 1:
nums = [1, 3, 2, 3, 1]

Valid pairs:
i	j	Pair	Condition
1	4	(3, 1)	3 > 2
2	4	(2, 1)	2 > 2? No
3	4	(3, 1)	3 > 2

Actually, the valid pairs are (3,1) at indices (1,4) and (3,1) at (3,4), plus (2,1) at (2,4) is not valid because the condition is strict.
Answer = 2

Example 2:
nums = [2, 4, 3, 5, 1]

Valid pairs: (2, 1), (4, 1), (3, 1), (5, 1)
Answer = 4.

2. Why use Merge Sort?
By Brute force approach we can solve in TC: O(n²), SC: O(1). This can give TLE for large inputs, So we use optimized approach using Merge Sort.


3. Optimized approach: [Modified Merge Sort + Divide & Conquer]   [TC: O(nlog n), SC: O(n)]
Optimization: Merge Sort divides the array into two sorted halves. Once both halves are sorted, we can count reverse pairs efficiently using two pointers.
We use three steps:
1. Divide the array into two halves.
2. Count reverse pairs between the two sorted halves.
3. Merge both halves into a single sorted array.

The important observation:
Suppose the two sorted halves are:
Left  = [1, 2, 3]
Right = [1, 3]

We need to find: Left[i] > 2*Right[j]
Because both halves are sorted, we can use two pointers.

4. Counting reverse pairs using two pointers
Let's understand this condition:
while (i <= mid && j <= right) {
    if ((long) nums[i] > 2L * nums[j]) {
        count += (mid - i + 1);
        j++;
    } else {
        i++;
    }
}

This is one possible counting strategy, but it is incorrect for arbitrary sorted halves because it assumes all remaining left elements satisfy the condition when the current left element does.

Correct strategy: Fix each element in the left half and move the right pointer forward.
int j = mid + 1;
for (int i = left; i <= mid; i++) {
    while (j <= right &&
           (long) nums[i] > 2L * nums[j]) {
        j++;
    }
    count += j - (mid + 1);
}

Why does this work?
- Both halves are sorted.
- For a fixed nums[i], all right-side elements before j satisfy the condition.
- As nums[i] increases, j never needs to move backwards.
- Therefore, we can count pairs in linear time.

5. Complete Java solution => See the code solution above
Important Java detail: We use (long) nums[i] and 2L * nums[j] to avoid integer overflow when multiplying by 2.


6. Visual dry run
Let's take:
nums = [1, 3, 2, 3, 1]

Expected answer = 2.
Step 1: Divide the array
Merge Sort recursively divides the array:

                    [1, 3, 2, 3, 1]
                           ↓
                [1, 3, 2]     [3, 1]
                    ↓           ↓
             [1, 3]   [2]   [3]    [1]

Continue dividing [1, 3] into [1] and [3].

Now recursion starts returning and merging sorted arrays.

Step 2: Count pairs in the left half
Original left half: [1, 3, 2]
After sorting: Left = [1, 2, 3]
There are no reverse pairs inside this half.

Step 3: Count pairs in the right half
Original right half: [3, 1]
Check: 3 > 2*1
       3 > 2   ✓

One reverse pair found.
Count = 1

After sorting:
Right = [1, 3]


Step 4: Count cross pairs
Now we have:
Left  = [1, 2, 3]
Right = [1, 3]

We need to count pairs where the first element comes from the left half and the second from the right half.

Initial pointers:
Left array/left pointer
        1       2       3
       i=0     i=1     i=2

Right array/right pointer
        1       3
       j=0     j=1

Iteration 1:
nums[i] = 1
nums[j] = 1

1 > 2 * 1
1 > 2  ❌
No pair. j remains at index 0.

Iteration 2:
nums[i] = 2
nums[j] = 1

2 > 2 * 1
2 > 2  ❌
No pair. j remains at index 0.

Iteration 3:
nums[i] = 3
nums[j] = 1

3 > 2 * 1
3 > 2  ✅
One pair found: (3, 1).

Move j forward:
nums[j] = 3
3 > 2 * 3
3 > 6  ❌


Stop.
Cross pairs = 1
Total count:
1 + 1 = 2

Step 5: Final merge
Merge the two sorted halves:
Left  = [1, 2, 3]
Right = [1, 3]
Merged = [1, 1, 2, 3, 3]

Final sorted array: 1 1 2 3 3
Answer = 2

7. Recursion and count summary
Operation	            Reverse pairs
Left half [1,3,2]	    0
Right half [3,1]	    1
Cross pairs	            1
Total	                2

Note: The actual second example [2,4,3,5,1] has answer 3, not 4. Its valid pairs are (4,1), (3,1) and (5,1).


8. Time and Space Complexity
Operation	                Complexity
Dividing array	            O(log n) levels
Counting pairs per level	O(n)
Merging per level	        O(n)
Total Time	                O(nlog n)
Auxiliary array	            O(n)
Recursion stack	            O(log n)
Total Space	                O(n)

9. Important interview points
Remember these four things:
1. Why Merge Sort? Because both halves become sorted, allowing efficient pair counting.
2. Why count before merge? Because we need two independently sorted halves to count cross pairs.
3. Why j doesn't move backwards? Because the left half is sorted in ascending order. As the left element increases, previously qualifying right elements continue to qualify.
4. Why 2L * nums[j]? To prevent integer overflow.

# Practice recommendation
After solving this problem, practice these related problems:
LeetCode	Problem	                                Concept
315	        Count of Smaller Numbers After Self	    Merge Sort      =>Similar to LC493
327	        Count of Range Sum	                    Merge Sort
912	        Sort an Array	                        Merge Sort
2426	    Number of Pairs Satisfying Inequality	Merge Sort

My recommendation: Don't memorize the code. Understand the countPairs() function separately. That is the most important and tricky part of Reverse Pairs.
 */