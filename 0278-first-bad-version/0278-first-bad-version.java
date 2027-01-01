public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int good = 0;

        while (n - good > 1) {
            int mid = (good + n) >>> 1;

            if (isBadVersion(mid))
                n = mid;
            else
                good = mid;
        }

        return n;
    }
}