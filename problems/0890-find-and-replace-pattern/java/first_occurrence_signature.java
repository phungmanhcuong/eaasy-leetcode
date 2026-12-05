class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        String target = signature(pattern);
        List<String> res = new ArrayList<>();
        for (String w : words) {
            if (signature(w).equals(target)) {
                res.add(w);
            }
        }
        return res;
    }

    /** Each letter replaced by the index of its first occurrence: "abb" -> 0,1,1 and "mee" -> 0,1,1. */
    private String signature(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            sb.append(s.indexOf(s.charAt(i))).append(',');
        }
        return sb.toString();
    }
}
