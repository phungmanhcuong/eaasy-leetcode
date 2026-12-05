class Solution {
    private final Map<Integer, List<String>> memo = new HashMap<>();
    private String s;
    private List<String> words;

    public List<String> wordBreak(String s, List<String> wordDict) {
        this.s = s;
        this.words = wordDict;
        return sentences(0);
    }

    /** Every way to write s[start..] as dictionary words separated by spaces. */
    private List<String> sentences(int start) {
        if (memo.containsKey(start)) {
            return memo.get(start);
        }
        List<String> res = new ArrayList<>();
        if (start == s.length()) {
            res.add(""); // one way to write nothing
        } else {
            for (String w : words) {
                if (s.startsWith(w, start)) {
                    for (String rest : sentences(start + w.length())) {
                        res.add(rest.isEmpty() ? w : w + " " + rest);
                    }
                }
            }
        }
        memo.put(start, res);
        return res;
    }
}
