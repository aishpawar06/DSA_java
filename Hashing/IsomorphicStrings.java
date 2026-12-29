/*
Problem: Isomorphic Strings
Platform: LeetCode 205
Level: Easy
Approach: Two HashMaps (Bidirectional Mapping)
Time Complexity: O(n)
Space Complexity: O(k), where k is the number of distinct characters
*/


package Hashing;
import java.util.HashMap;
public class IsomorphicStrings {

    public static boolean isIsomorphic(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Character> map = new HashMap<>();
        HashMap<Character, Character> reverseMap = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {

            // Forward mapping: s -> t
            if (map.containsKey(s.charAt(i))) {

                if (map.get(s.charAt(i)) != t.charAt(i)) {
                    return false;
                }

            } else {
                map.put(s.charAt(i), t.charAt(i));
            }

            // Reverse mapping: t -> s
            if (reverseMap.containsKey(t.charAt(i))) {

                if (reverseMap.get(t.charAt(i)) != s.charAt(i)) {
                    return false;
                }

            } else {
                reverseMap.put(t.charAt(i), s.charAt(i));
            }
        }

        return true;
    }

    public static void main(String[] args) {

        System.out.println(isIsomorphic("egg", "add"));    // true
        System.out.println(isIsomorphic("foo", "bar"));    // false
        System.out.println(isIsomorphic("paper", "title")); // true
        System.out.println(isIsomorphic("bad", "caa"));    // false
        System.out.println(isIsomorphic("ab", "aa"));      // false
    }
}
