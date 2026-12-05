class Solution {
    public int maxPalindromesAfterOperations(String[] words) {
        int[] freq = new int[26];
        int[] lengths = new int[words.length];
        for (int i = 0; i < words.length; i++) {
            lengths[i] = words[i].length();
            for (char c : words[i].toCharArray()) {
                freq[c - 'a']++;
            }
        }
        int pairs = 0; // pairs of equal letters, from all words together
        for (int f : freq) {
            pairs += f / 2;
        }
        Arrays.sort(lengths); // short words need fewer pairs
        int done = 0;
        for (int len : lengths) {
            if (pairs < len / 2) {
                break;
            }
            pairs -= len / 2; // the middle letter of an odd word can be anything
            done++;
        }
        return done;
    }
}
