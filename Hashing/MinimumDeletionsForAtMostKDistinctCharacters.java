/*
    Problem: Minimum Deletions for At Most K Distinct Characters
    Platform: LeetCode 3545
    Level: Easy
    Approach: HashMap + Greedy
    Time Complexity: O(n + d^2)
    Space Complexity: O(d)
    d = Number of distinct characters
*/

package Hashing;
import java.util.HashMap;
import java.util.Collections;

public class MinimumDeletionsForAtMostKDistinctCharacters {

    public int minDeletion(String s, int k) {

        HashMap<Character, Integer> map = new HashMap<>();

        // Count frequency of each character
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int ans = 0;
        int toRemove = map.size() - k;

        // Remove characters with the smallest frequencies
        for (int i = 0; i < toRemove; i++) {

            int minValue = Collections.min(map.values());

            ans += minValue;

            map.values().remove(minValue);
        }

        return ans;
    }

    public static void main(String[] args) {

        MinimumDeletionsForAtMostKDistinctCharacters obj =
                new MinimumDeletionsForAtMostKDistinctCharacters();

        String s = "aaabbbccdde";
        int k = 2;

        System.out.println("String: " + s);
        System.out.println("Maximum distinct characters allowed: " + k);
        System.out.println("Minimum deletions: " + obj.minDeletion(s, k));
    }
}
