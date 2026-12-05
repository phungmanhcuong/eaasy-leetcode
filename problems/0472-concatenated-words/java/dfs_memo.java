class Solution {
    private Set<String> dict;

    public List<String> findAllConcatenatedWordsInADict(String[] words) {
        dict = new HashSet<>(Arrays.asList(words));
        List<String> res = new ArrayList<>();
        for (String w : words) {
            if (!w.isEmpty() && split(w, 0, 0, new Boolean[w.length() + 1])) {
                res.add(w);
            }
        }
        return res;
    }

    /** Can w[start..] be split into dictionary words, such that the whole word uses at least two pieces? */
    private boolean split(String w, int start, int pieces, Boolean[] memo) {
        if (start == w.length()) {
            return pieces >= 2;
        }
        if (pieces >= 1 && memo[start] != null) {
            return memo[start]; // for start > 0 at least one piece has been used: the answer depends on start only
        }
        boolean res = false;
        for (int end = start + 1; end <= w.length() && !res; end++) {
            if (start == 0 && end == w.length()) {
                break; // the word itself is not a piece
            }
            if (dict.contains(w.substring(start, end))) {
                res = split(w, end, pieces + 1, memo);
            }
        }
        if (pieces >= 1) {
            memo[start] = res;
        }
        return res;
    }
}
