/*
    Problem: Maximum Product Subarray
    Platform: LeetCode 152
    Level: Medium
    Approach: Prefix and Suffix Product
    Time Complexity: O(n)
    Space Complexity: O(1)
*/
package Arrays;
public class MaximumProductSubarray {

    public int maxProduct(int[] nums) {

        int prefix = 1;
        int suffix = 1;
        int ans = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {

            if (prefix == 0) {
                prefix = 1;
            }

            if (suffix == 0) {
                suffix = 1;
            }

            prefix = prefix * nums[i];
            suffix = suffix * nums[nums.length - i - 1];

            ans = Math.max(ans, Math.max(prefix, suffix));
        }

        return ans;
    }

    public static void main(String[] args) {

        MaximumProductSubarray obj = new MaximumProductSubarray();

        int[] nums = {2, 3, -2, 4};

        System.out.println("Maximum Product: " + obj.maxProduct(nums));
    }
}
