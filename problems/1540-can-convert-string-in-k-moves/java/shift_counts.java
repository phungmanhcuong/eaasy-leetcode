class Solution {
    public boolean canConvertString(String s, String t, int k) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] used = new int[26]; // how many positions already took each shift
        for (int i = 0; i < s.length(); i++) {
            int d = (t.charAt(i) - s.charAt(i) + 26) % 26; // shift needed here
            if (d == 0) {
                continue;
            }
            long move = d + 26L * used[d]; // the next free move that shifts by d
            if (move > k) {
                return false;
            }
            used[d]++;
        }
        return true;
    }
}
