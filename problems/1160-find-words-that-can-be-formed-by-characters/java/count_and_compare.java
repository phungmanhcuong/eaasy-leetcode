class Solution {
    public int countCharacters(String[] words, String chars) {
        int[] available = new int[26];
        for (char c : chars.toCharArray()) {
            available[c - 'a']++;
        }
        int total = 0;
        for (String word : words) {
            int[] need = new int[26];
            boolean good = true;
            for (char c : word.toCharArray()) {
                if (++need[c - 'a'] > available[c - 'a']) {
                    good = false; // this letter is needed more often than it is available
                    break;
                }
            }
            if (good) {
                total += word.length();
            }
        }
        return total;
    }
}
