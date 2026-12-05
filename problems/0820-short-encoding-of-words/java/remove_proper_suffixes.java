class Solution {
    public int minimumLengthEncoding(String[] words) {
        Set<String> needed = new HashSet<>(Arrays.asList(words)); // duplicates collapse here
        for (String w : words) {
            for (int i = 1; i < w.length(); i++) {
                needed.remove(w.substring(i)); // a proper suffix of w is covered by w
            }
        }
        int length = 0;
        for (String w : needed) {
            length += w.length() + 1; // the word and its '#'
        }
        return length;
    }
}
