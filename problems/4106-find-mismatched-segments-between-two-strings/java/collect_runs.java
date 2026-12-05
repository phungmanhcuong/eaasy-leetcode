class Solution {
    public List<List<String>> findMismatchedSegments(String s1, String s2) {
        List<List<String>> res = new ArrayList<>();
        int n = s1.length();
        int start = -1; // start of the current differing run
        for (int i = 0; i <= n; i++) {
            boolean differs = i < n && s1.charAt(i) != s2.charAt(i);
            if (differs && start < 0) {
                start = i;
            } else if (!differs && start >= 0) {
                res.add(List.of(s1.substring(start, i), s2.substring(start, i))); // the run just ended
                start = -1;
            }
        }
        return res;
    }
}
