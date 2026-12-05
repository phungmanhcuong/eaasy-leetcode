class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        List<String> res = new ArrayList<>();
        for (String w : words) {
            if (matches(w, pattern)) {
                res.add(w);
            }
        }
        return res;
    }

    private boolean matches(String word, String pattern) {
        char[] toWord = new char[26]; // pattern letter -> word letter
        char[] toPattern = new char[26]; // word letter -> pattern letter
        for (int i = 0; i < word.length(); i++) {
            char p = pattern.charAt(i);
            char w = word.charAt(i);
            if (toWord[p - 'a'] == 0 && toPattern[w - 'a'] == 0) {
                toWord[p - 'a'] = w;
                toPattern[w - 'a'] = p;
            } else if (toWord[p - 'a'] != w || toPattern[w - 'a'] != p) {
                return false; // one of the two directions disagrees
            }
        }
        return true;
    }
}
