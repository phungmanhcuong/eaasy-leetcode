class Solution {
    public boolean makeEqual(String[] words) {
        int[] count = new int[26];
        for (String w : words) {
            for (char c : w.toCharArray()) {
                count[c - 'a']++;
            }
        }
        for (int c : count) {
            if (c % words.length != 0) {
                return false; // this letter cannot be shared out evenly
            }
        }
        return true;
    }
}
