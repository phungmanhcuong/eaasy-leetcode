class Solution {
    public List<List<String>> partition(String s) {
        int n = s.length();
        boolean[][] pal = new boolean[n][n]; // pal[i][j]: s[i..j] is a palindrome
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                pal[i][j] = s.charAt(i) == s.charAt(j) && (j - i < 2 || pal[i + 1][j - 1]);
            }
        }
        List<List<String>> res = new ArrayList<>();
        build(s, 0, pal, new ArrayList<>(), res);
        return res;
    }

    private void build(String s, int start, boolean[][] pal, List<String> parts, List<List<String>> res) {
        if (start == s.length()) {
            res.add(new ArrayList<>(parts));
            return;
        }
        for (int end = start; end < s.length(); end++) {
            if (pal[start][end]) { // the next piece is s[start..end]
                parts.add(s.substring(start, end + 1));
                build(s, end + 1, pal, parts, res);
                parts.remove(parts.size() - 1);
            }
        }
    }
}
