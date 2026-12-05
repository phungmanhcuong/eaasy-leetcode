class Solution {
    public String shortestCompletingWord(String licensePlate, String[] words) {
        int[] need = new int[26];
        for (char c : licensePlate.toCharArray()) {
            if (Character.isLetter(c)) {
                need[Character.toLowerCase(c) - 'a']++;
            }
        }
        String best = null;
        for (String w : words) {
            if (best != null && w.length() >= best.length()) {
                continue; // not shorter: an earlier word of the same length wins
            }
            int[] have = new int[26];
            for (char c : w.toCharArray()) {
                have[c - 'a']++;
            }
            boolean covers = true;
            for (int i = 0; i < 26 && covers; i++) {
                covers = have[i] >= need[i];
            }
            if (covers) {
                best = w;
            }
        }
        return best;
    }
}
