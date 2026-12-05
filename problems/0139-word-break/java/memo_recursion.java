class Solution {
    private String s;
    private List<String> words;
    private Boolean[] memo;

    public boolean wordBreak(String s, List<String> wordDict) {
        this.s = s;
        this.words = wordDict;
        memo = new Boolean[s.length()];
        return can(0);
    }

    /** Can s[start..] be segmented? */
    private boolean can(int start) {
        if (start == s.length()) {
            return true;
        }
        if (memo[start] != null) {
            return memo[start];
        }
        boolean res = false;
        for (String w : words) {
            if (s.startsWith(w, start) && can(start + w.length())) { // w as the next word
                res = true;
                break;
            }
        }
        memo[start] = res;
        return res;
    }
}
