class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        int[] rank = new int[26];
        for (int i = 0; i < 26; i++) {
            rank[order.charAt(i) - 'a'] = i;
        }
        for (int w = 0; w + 1 < words.length; w++) {
            String a = words[w];
            String b = words[w + 1];
            int i = 0;
            while (i < a.length() && i < b.length() && a.charAt(i) == b.charAt(i)) {
                i++; // skip the common prefix
            }
            if (i == b.length() && i < a.length()) {
                return false; // b is a proper prefix of a: the longer word may not come first
            }
            if (i < a.length() && i < b.length() && rank[a.charAt(i) - 'a'] > rank[b.charAt(i) - 'a']) {
                return false; // the first difference decides
            }
        }
        return true;
    }
}
