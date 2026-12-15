
/*
    Problem: Guess Number Higher or Lower
    Platform: LeetCode 374
    Level: Easy
    Approach: Binary Search
    Time Complexity: O(log n)
    Space Complexity: O(1)
*/
package BinarySearch;
import java.util.Scanner;

class GuessGame {
    private int pick = 7;

    public int guess(int num) {
        if (num > pick) {
            return -1;
        } else if (num < pick) {
            return 1;
        } else {
            return 0;
        }
    }
}

public class GuessNumber extends GuessGame {

    public int guessNumber(int n) {
        int lb = 1;
        int rb = n;

        while (lb <= rb) {
            int mid = lb + (rb - lb) / 2;
            int ans = guess(mid);

            if (ans == -1) {
                rb = mid - 1;
            } else if (ans == 1) {
                lb = mid + 1;
            } else {
                return mid;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        GuessNumber obj = new GuessNumber();

        System.out.println("Picked number: " + obj.guessNumber(n));

        sc.close();
    }
}
