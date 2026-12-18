/*
Problem: Remove K Digits
Platform: LeetCode 402
Level: Medium
Approach: Monotonic Stack (Greedy)
Time Complexity: O(n)
Space Complexity: O(n)
*/

package Stack;
import java.util.Stack;

public class RemoveKDigits {

    public String removeKdigits(String num, int k) {

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < num.length(); i++) {

            char digit = num.charAt(i);

            while (!stack.isEmpty() && k > 0 && stack.peek() > digit) {
                stack.pop();
                k--;
            }

            stack.push(digit);
        }

        // Remove remaining digits from the end
        while (k > 0 && !stack.isEmpty()) {
            stack.pop();
            k--;
        }

        // Build the result
        StringBuilder result = new StringBuilder();

        for (char digit : stack) {
            result.append(digit);
        }

        // Remove leading zeros
        int i = 0;

        while (i < result.length() && result.charAt(i) == '0') {
            i++;
        }

        String answer = result.substring(i);

        return answer.isEmpty() ? "0" : answer;
    }

    public static void main(String[] args) {

        RemoveKDigits obj = new RemoveKDigits();

        String num = "1432219";
        int k = 3;

        System.out.println("Original Number: " + num);
        System.out.println("Digits to Remove: " + k);
        System.out.println("Smallest Number: " + obj.removeKdigits(num, k));
    }
}
