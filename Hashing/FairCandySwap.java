/*
    Problem: Fair Candy Swap
    Platform: LeetCode 888
    Level: Easy
    Approach: HashSet + Mathematics
    Time Complexity: O(n + m)
    Space Complexity: O(m)
*/
package Hashing;
import java.util.*;

public class FairCandySwap {

    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        HashSet<Integer> set = new HashSet<>();

        int sumA = 0;
        int sumB = 0;

        for (int i = 0; i < aliceSizes.length; i++) {
            sumA += aliceSizes[i];
        }

        for (int i = 0; i < bobSizes.length; i++) {
            sumB += bobSizes[i];
            set.add(bobSizes[i]);
        }

        for (int i = 0; i < aliceSizes.length; i++) {
            int y = ((sumB - sumA) / 2) + aliceSizes[i];

            if (set.contains(y)) {
                return new int[]{aliceSizes[i], y};
            }
        }

        return new int[]{0, 0};
    }

    public static void main(String[] args) {

        int[] aliceSizes = {1, 2, 5};
        int[] bobSizes = {2, 4};

        FairCandySwap obj = new FairCandySwap();

        int[] result = obj.fairCandySwap(aliceSizes, bobSizes);

        System.out.println("Alice gives: " + result[0]);
        System.out.println("Bob gives: " + result[1]);
    }
}
