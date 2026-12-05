class Solution {
    public String longestNiceSubstring(String s) {
        Set<Character> present = new HashSet<>();
        for (char c : s.toCharArray()) {
            present.add(c);
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!present.contains(Character.toUpperCase(c)) || !present.contains(Character.toLowerCase(c))) {
                // c can never be in a nice substring: the answer lies fully on one side of it
                String left = longestNiceSubstring(s.substring(0, i));
                String right = longestNiceSubstring(s.substring(i + 1));
                return left.length() >= right.length() ? left : right; // the earlier one on ties
            }
        }
        return s; // every letter has its other case here: the whole string is nice
    }
}
