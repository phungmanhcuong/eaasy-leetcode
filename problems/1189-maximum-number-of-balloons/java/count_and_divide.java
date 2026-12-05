class Solution {
    public int maxNumberOfBalloons(String text) {
        int[] count = new int[26];
        for (char c : text.toCharArray()) {
            count[c - 'a']++;
        }
        int words = count['b' - 'a'];
        words = Math.min(words, count['a' - 'a']);
        words = Math.min(words, count['n' - 'a']);
        words = Math.min(words, count['l' - 'a'] / 2); // two of each per word
        words = Math.min(words, count['o' - 'a'] / 2);
        return words;
    }
}
