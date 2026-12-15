
/*
    Problem: Find Smallest Letter Greater Than Target
    Platform: LeetCode 744
    Level: Easy
    Approach: Binary Search (Upper Bound)
    Time Complexity: O(log n)
    Space Complexity: O(1)
*/
package BinarySearch;
public class NextGreatestLetter {

    public char nextGreatestLetter(char[] letters, char target) {
        int lb = 0;
        int ub = letters.length - 1;

        char ans = letters[0];

        while (lb <= ub) {
            int mid = lb + (ub - lb) / 2;

            if (letters[mid] <= target) {
                lb = mid + 1;
            } else {
                ans = letters[mid];
                ub = mid - 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        char[] letters = {'a', 'c', 'f', 'f', 'h', 'k', 'm', 'p', 't'};
        char target = 'h';

        NextGreatestLetter obj = new NextGreatestLetter();

        System.out.println("Answer: " + obj.nextGreatestLetter(letters, target));
    }
}
