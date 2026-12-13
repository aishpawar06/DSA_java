
/*
    Problem: Valid Perfect Square
    Platform: LeetCode 367
    Level: Easy
    Approach: Binary Search
    Time Complexity: O(log n)
    Space Complexity: O(1)
*/
package BinarySearch;
import java.util.Scanner;

public class ValidPerfectSquare {

    public static boolean isPerfectSquare(int num) {
        int lb = 0;
        int rb = num;

        while (lb <= rb) {
            int mid = lb + (rb - lb) / 2;
            long sqr = (long) mid * mid;

            if (sqr > num) {
                rb = mid - 1;
            } else if (sqr < num) {
                lb = mid + 1;
            } else {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        System.out.println(isPerfectSquare(num));

        sc.close();
    }
}
