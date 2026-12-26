/*
    Problem: Search in Rotated Sorted Array II
    Platform: LeetCode 81
    Level: Medium
    Approach: Modified Binary Search (Handling Duplicates)
    Time Complexity: O(n) worst case, O(log n) average case
    Space Complexity: O(1)
*/
package BinarySearch;
public class SearchInRotatedSortedArrayII {

    public static boolean search(int[] nums, int target) {

        int st = 0;
        int end = nums.length - 1;

        while (st <= end) {

            int mid = st + (end - st) / 2;

            if (nums[mid] == target) {
                return true;
            }

            // Handle duplicate elements
            if (nums[st] == nums[mid] && nums[mid] == nums[end]) {
                st++;
                end--;
                continue;
            }

            // Left half is sorted
            if (nums[st] <= nums[mid]) {

                if (nums[st] <= target && target <= nums[mid]) {
                    end = mid - 1;
                } else {
                    st = mid + 1;
                }

            }
            // Right half is sorted
            else {

                if (nums[mid] <= target && target <= nums[end]) {
                    st = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {

        int[] nums1 = {2, 5, 6, 0, 0, 1, 2};
        int target1 = 0;

        int[] nums2 = {2, 5, 6, 0, 0, 1, 2};
        int target2 = 3;

        int[] nums3 = {1, 0, 1, 1, 1};
        int target3 = 0;

        System.out.println(search(nums1, target1)); // true
        System.out.println(search(nums2, target2)); // false
        System.out.println(search(nums3, target3)); // true
    }
}
