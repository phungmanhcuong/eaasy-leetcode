class Solution {
    public int largestVariance(String s) {
        boolean[] present = new boolean[26];
        for (char c : s.toCharArray()) {
            present[c - 'a'] = true;
        }
        int best = 0;
        for (int a = 0; a < 26; a++) { // a counts +1 (should be the most common)
            for (int b = 0; b < 26; b++) { // b counts -1 (should be the least common)
                if (a == b || !present[a] || !present[b]) {
                    continue;
                }
                int any = 0; // best sum of a substring ending here (it may have no b)
                int withB = Integer.MIN_VALUE / 2; // best sum of one ending here with at least one b
                for (char ch : s.toCharArray()) {
                    int c = ch - 'a';
                    if (c == a) {
                        any = Math.max(any, 0) + 1;
                        withB = withB + 1;
                    } else if (c == b) {
                        any = Math.max(any, 0) - 1; // this b is in it, so both values match now
                        withB = any;
                    }
                    best = Math.max(best, withB);
                }
            }
        }
        return best;
    }
}
