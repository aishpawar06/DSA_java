/*
    Problem: Search in Rotated Sorted Array
    Platform: LeetCode 33
    Level: Medium
    Approach: Modified Binary Search
    Time Complexity: O(log n)
    Space Complexity: O(1)
*/
package BinarySearch;
public class SearchInRotatedSortedArray {

    public static int search(int[] nums, int target) {

        int st = 0;
        int end = nums.length - 1;

        while (st <= end) {

            int mid = st + (end - st) / 2;

            if (nums[mid] == target) {
                return mid;
            }
            
            if (nums[st] <= nums[mid]) {

                if (nums[st] <= target && target <= nums[mid]) {
                    end = mid - 1;
                } else {
                    st = mid + 1;
                }

            } 
            else {

                if (nums[mid] <= target && target <= nums[end]) {
                    st = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;

        int result = search(nums, target);

        System.out.println("Target index: " + result);
    }
}
