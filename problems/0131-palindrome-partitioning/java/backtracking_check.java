class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        build(s, 0, new ArrayList<>(), res);
        return res;
    }

    private void build(String s, int start, List<String> parts, List<List<String>> res) {
        if (start == s.length()) {
            res.add(new ArrayList<>(parts));
            return;
        }
        for (int end = start; end < s.length(); end++) {
            if (isPalindrome(s, start, end)) {
                parts.add(s.substring(start, end + 1));
                build(s, end + 1, parts, res);
                parts.remove(parts.size() - 1);
            }
        }
    }

    private boolean isPalindrome(String s, int lo, int hi) {
        while (lo < hi) {
            if (s.charAt(lo++) != s.charAt(hi--)) {
                return false;
            }
        }
        return true;
    }
}
