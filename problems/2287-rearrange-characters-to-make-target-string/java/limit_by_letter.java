class Solution {
    public int rearrangeCharacters(String s, String target) {
        int[] have = new int[26];
        int[] need = new int[26];
        for (char c : s.toCharArray()) {
            have[c - 'a']++;
        }
        for (char c : target.toCharArray()) {
            need[c - 'a']++;
        }
        int copies = Integer.MAX_VALUE;
        for (int i = 0; i < 26; i++) {
            if (need[i] > 0) {
                copies = Math.min(copies, have[i] / need[i]); // the scarcest letter decides
            }
        }
        return copies;
    }
}
