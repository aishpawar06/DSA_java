/*
    Problem: Single Element in a Sorted Array
    Platform: LeetCode 540
    Level: Medium
    Approach: Binary Search (Index Parity)
    Time Complexity: O(log n)
    Space Complexity: O(1)
*/
package BinarySearch;
public class SingleElementInSortedArray {

    public int singleNonDuplicate(int[] nums) {

        int lb = 0;
        int ub = nums.length - 1;

        while (lb < ub) {

            int mid = lb + (ub - lb) / 2;

            if (mid % 2 == 1) {
                mid--;
            }

            if (nums[mid] == nums[mid + 1]) {
                lb = mid + 2;
            } else {
                ub = mid;
            }
        }

        return nums[lb];
    }

    public static void main(String[] args) {

        SingleElementInSortedArray obj = new SingleElementInSortedArray();

        int[] nums = {1, 1, 2, 2, 3, 4, 4, 5, 5};

        System.out.println("Single Element: " + obj.singleNonDuplicate(nums));
    }
}
