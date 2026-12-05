class Solution {
    public int minimumBuckets(String hamsters) {
        char[] s = hamsters.toCharArray();
        int n = s.length;
        int buckets = 0;
        for (int i = 0; i < n; i++) {
            if (s[i] != 'H') {
                continue;
            }
            if (i > 0 && s[i - 1] == 'B') {
                continue; // already fed from the left
            }
            if (i + 1 < n && s[i + 1] == '.') {
                s[i + 1] = 'B'; // the right side can also feed the next hamster
                buckets++;
            } else if (i > 0 && s[i - 1] == '.') {
                s[i - 1] = 'B';
                buckets++;
            } else {
                return -1; // hamsters (or walls) on both sides
            }
        }
        return buckets;
    }
}
