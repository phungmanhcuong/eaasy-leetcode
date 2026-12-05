class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        if (words.length != pattern.length()) {
            return false;
        }
        Map<Character, String> toWord = new HashMap<>();
        Map<String, Character> toLetter = new HashMap<>();
        for (int i = 0; i < words.length; i++) {
            char letter = pattern.charAt(i);
            String word = words[i];
            String knownWord = toWord.putIfAbsent(letter, word); // null when the letter is new
            Character knownLetter = toLetter.putIfAbsent(word, letter);
            if ((knownWord != null && !knownWord.equals(word)) || (knownLetter != null && knownLetter != letter)) {
                return false; // the letter already means another word, or the word belongs to another letter
            }
        }
        return true;
    }
}
