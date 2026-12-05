class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        Set<String> words = new HashSet<>(wordDict);
        // good[i]: the suffix s[i..] can be segmented (problem 139, computed from the back)
        boolean[] good = new boolean[n + 1];
        good[n] = true;
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i + 1; j <= n && !good[i]; j++) {
                good[i] = good[j] && words.contains(s.substring(i, j));
            }
        }
        List<String> res = new ArrayList<>();
        if (good[0]) {
            build(s, 0, words, good, new ArrayList<>(), res);
        }
        return res;
    }

    private void build(String s, int start, Set<String> words, boolean[] good, List<String> parts, List<String> res) {
        if (start == s.length()) {
            res.add(String.join(" ", parts));
            return;
        }
        for (int end = start + 1; end <= s.length(); end++) {
            if (good[end] && words.contains(s.substring(start, end))) { // only steps that can still finish
                parts.add(s.substring(start, end));
                build(s, end, words, good, parts, res);
                parts.remove(parts.size() - 1);
            }
        }
    }
}
