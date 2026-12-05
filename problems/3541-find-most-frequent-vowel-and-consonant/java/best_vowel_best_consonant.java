class Solution {
    public int maxFreqSum(String s) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        int vowel = 0;
        int consonant = 0;
        for (int c = 0; c < 26; c++) {
            if ("aeiou".indexOf('a' + c) >= 0) {
                vowel = Math.max(vowel, count[c]);
            } else {
                consonant = Math.max(consonant, count[c]);
            }
        }
        return vowel + consonant;
    }
}
