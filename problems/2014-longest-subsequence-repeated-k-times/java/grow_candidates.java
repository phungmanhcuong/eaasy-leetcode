class Solution {
    public String longestSubsequenceRepeatedK(String s, int k) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        List<Character> usable = new ArrayList<>(); // letters that can appear in the answer at all
        for (int c = 0; c < 26; c++) {
            if (count[c] >= k) {
                usable.add((char) ('a' + c));
            }
        }
        String best = "";
        Deque<String> queue = new ArrayDeque<>();
        queue.add("");
        while (!queue.isEmpty()) { // level by level: longer candidates come later
            String cur = queue.poll();
            for (char c : usable) {
                String next = cur + c;
                if (repeatedIsSubsequence(s, next, k)) {
                    queue.add(next);
                    // later candidates are at least as long; within a length, letters were tried in order
                    if (next.length() > best.length() || next.compareTo(best) > 0) {
                        best = next;
                    }
                }
            }
        }
        return best;
    }

    /** Is `seq` repeated k times a subsequence of s? */
    private boolean repeatedIsSubsequence(String s, String seq, int k) {
        int j = 0;
        int need = seq.length() * k;
        for (int i = 0; i < s.length() && j < need; i++) {
            if (s.charAt(i) == seq.charAt(j % seq.length())) {
                j++;
            }
        }
        return j == need;
    }
}
