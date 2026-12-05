class Solution {
    public int countKSubsequencesWithMaxBeauty(String s, int k) {
        final long mod = 1_000_000_007;
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        List<Integer> counts = new ArrayList<>();
        for (int f : freq) {
            if (f > 0) {
                counts.add(f);
            }
        }
        if (k > counts.size()) {
            return 0; // not enough different letters
        }
        counts.sort(Collections.reverseOrder());
        int cut = counts.get(k - 1); // the smallest count we must use
        long ways = 1;
        int forced = 0; // letters with a count above the cut: always chosen
        int tied = 0; // letters with exactly the cut count
        for (int f : counts) {
            if (f > cut) {
                ways = ways * f % mod; // any copy of this letter
                forced++;
            } else if (f == cut) {
                tied++;
            }
        }
        int need = k - forced; // how many tied letters we still choose
        ways = ways * comb(tied, need) % mod;
        for (int i = 0; i < need; i++) {
            ways = ways * cut % mod;
        }
        return (int) ways;
    }

    private long comb(int n, int r) {
        long c = 1;
        for (int i = 0; i < r; i++) {
            c = c * (n - i) / (i + 1); // n is at most 26, so this stays exact
        }
        return c;
    }
}
