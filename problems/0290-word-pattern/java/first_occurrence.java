class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        if (words.length != pattern.length()) {
            return false;
        }
        Map<Character, Integer> firstLetter = new HashMap<>(); // letter -> index of its first occurrence
        Map<String, Integer> firstWord = new HashMap<>();
        for (int i = 0; i < words.length; i++) {
            Integer a = firstLetter.putIfAbsent(pattern.charAt(i), i);
            Integer b = firstWord.putIfAbsent(words[i], i);
            if (!Objects.equals(a, b)) {
                return false; // the letter and the word were not first seen at the same position
            }
        }
        return true;
    }
}
