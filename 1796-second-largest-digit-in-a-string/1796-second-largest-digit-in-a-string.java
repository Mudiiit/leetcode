class Solution {
    public int secondHighest(String s) {
        int first = -1, second = -1;

        for (int i = 0, n = s.length(); i < n; i++) {
            int digit = s.charAt(i) - '0';

            if (digit > 9) continue;

            if (digit > first) {
                second = first;
                first = digit;
            } else if (digit < first && digit > second) {
                second = digit;
            }

            if (second == 8) return 8;
        }

        return second;
    }
}