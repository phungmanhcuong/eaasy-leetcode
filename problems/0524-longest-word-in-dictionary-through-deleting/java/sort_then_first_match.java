class Solution {
    public String findLongestWord(String s, List<String> dictionary) {
        List<String> words = new ArrayList<>(dictionary);
        // longest first; among equal lengths the alphabetically smaller first
        words.sort((a, b) -> a.length() != b.length() ? Integer.compare(b.length(), a.length()) : a.compareTo(b));
        for (String w : words) {
            int i = 0;
            for (int j = 0; j < s.length() && i < w.length(); j++) {
                if (w.charAt(i) == s.charAt(j)) {
                    i++;
                }
            }
            if (i == w.length()) {
                return w; // the first match in this order is the best
            }
        }
        return "";
    }
}
