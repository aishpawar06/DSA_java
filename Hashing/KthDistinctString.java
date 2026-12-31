/*
Problem: Kth Distinct String in an Array
Platform: LeetCode 2053
Level: Easy
Approach: HashMap (Frequency Counting) + Array Traversal
Time Complexity: O(n) average
Space Complexity: O(n)
*/

package Hashing;
import java.util.HashMap;
public class KthDistinctString {

    public static String kthDistinct(String[] arr, int k) {

        HashMap<String, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        for (int i = 0; i < arr.length; i++) {

            if (map.get(arr[i]) == 1) {
                k--;

                if (k == 0) {
                    return arr[i];
                }
            }
        }

        return "";
    }

    public static void main(String[] args) {

        String[] arr1 = {"d", "b", "c", "b", "c", "a"};
        System.out.println(kthDistinct(arr1, 2)); // a

        String[] arr2 = {"aaa", "aa", "a"};
        System.out.println(kthDistinct(arr2, 1)); // aaa

        String[] arr3 = {"a", "b", "a"};
        System.out.println(kthDistinct(arr3, 3)); // ""

        String[] arr4 = {"a", "b", "c", "d"};
        System.out.println(kthDistinct(arr4, 3)); // c
    }
}
