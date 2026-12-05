class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> words = new HashSet<>(wordDict);
        int longest = 0;
        for (String w : wordDict) {
            longest = Math.max(longest, w.length());
        }
        int n = s.length();
        boolean[] ok = new boolean[n + 1]; // ok[i]: the first i characters can be segmented
        ok[0] = true; // the empty prefix
        for (int i = 1; i <= n; i++) {
            // the last word is s[j..i); it cannot be longer than the longest dictionary word
            for (int j = i - 1; j >= Math.max(0, i - longest) && !ok[i]; j--) {
                ok[i] = ok[j] && words.contains(s.substring(j, i));
            }
        }
        return ok[n];
    }
}
