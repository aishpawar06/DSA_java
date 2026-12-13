/*
    Problem: First Bad Version
    Platform: LeetCode 278
    Level: Easy
    Approach: Binary Search (Lower Bound)
    Time Complexity: O(log n)
    Space Complexity: O(1)
*/

package BinarySearch;
class VersionControl {
    private int firstBadVersion = 4;

    public boolean isBadVersion(int version) {
        return version >= firstBadVersion;
    }
}

public class FirstBadVersion extends VersionControl {

    public int firstBadVersion(int n) {
        int lb = 1;
        int rb = n;

        while (lb < rb) {
            int mid = lb + (rb - lb) / 2;

            if (!isBadVersion(mid)) {
                lb = mid + 1;
            } else {
                rb = mid;
            }
        }

        return lb;
    }

    public static void main(String[] args) {
        int n = 5;

        FirstBadVersion obj = new FirstBadVersion();

        System.out.println(obj.firstBadVersion(n));
    }
}
