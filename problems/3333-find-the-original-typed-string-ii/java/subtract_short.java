class Solution {
    public int possibleStringCount(String word, int k) {
        final long mod = 1_000_000_007;
        List<Integer> runs = new ArrayList<>();
        for (int i = 0; i < word.length(); ) {
            int j = i;
            while (j < word.length() && word.charAt(j) == word.charAt(i)) {
                j++;
            }
            runs.add(j - i);
            i = j;
        }
        long total = 1;
        for (int len : runs) {
            total = total * len % mod; // each run could have been 1..len long
        }
        int m = runs.size();
        if (m >= k) {
            return (int) total; // every original has at least m >= k letters
        }
        int budget = k - 1 - m; // extra letters (beyond 1 per run) an original shorter than k can have
        long[] ways = new long[budget + 1]; // ways[e]: originals so far using e extra letters
        ways[0] = 1;
        for (int len : runs) {
            long[] next = new long[budget + 1];
            long window = 0; // sum of ways[e - len + 1 .. e]
            for (int e = 0; e <= budget; e++) {
                window = (window + ways[e]) % mod;
                if (e - len >= 0) {
                    window = (window - ways[e - len] + mod) % mod; // this run adds 0..len-1 extra letters
                }
                next[e] = window;
            }
            ways = next;
        }
        long tooShort = 0;
        for (long w : ways) {
            tooShort = (tooShort + w) % mod;
        }
        return (int) ((total - tooShort + mod) % mod);
    }
}
