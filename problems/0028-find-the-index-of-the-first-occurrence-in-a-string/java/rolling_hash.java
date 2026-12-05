class Solution {
    private static final long MOD = 1_000_000_007L;
    private static final long BASE = 131;

    public int strStr(String haystack, String needle) {
        int n = haystack.length();
        int m = needle.length();
        if (m > n) {
            return -1;
        }
        long high = 1; // BASE^(m-1): the weight of the character that leaves the window
        for (int i = 1; i < m; i++) {
            high = high * BASE % MOD;
        }
        long want = 0;
        long have = 0;
        for (int i = 0; i < m; i++) {
            want = (want * BASE + needle.charAt(i)) % MOD;
            have = (have * BASE + haystack.charAt(i)) % MOD;
        }
        for (int start = 0; ; start++) {
            // equal hashes can be a coincidence: confirm with a real comparison
            if (have == want && haystack.startsWith(needle, start)) {
                return start;
            }
            if (start + m == n) {
                return -1;
            }
            have = (have - haystack.charAt(start) * high % MOD + MOD) % MOD; // drop the left character
            have = (have * BASE + haystack.charAt(start + m)) % MOD; // add the right character
        }
    }
}
