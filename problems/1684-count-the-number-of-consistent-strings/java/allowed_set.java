class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        boolean[] ok = new boolean[26];
        for (char c : allowed.toCharArray()) {
            ok[c - 'a'] = true;
        }
        int count = 0;
        for (String w : words) {
            boolean good = true;
            for (char c : w.toCharArray()) {
                if (!ok[c - 'a']) {
                    good = false;
                    break;
                }
            }
            if (good) {
                count++;
            }
        }
        return count;
    }
}
