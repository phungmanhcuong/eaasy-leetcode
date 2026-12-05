class Solution {
    public boolean checkStrings(String s1, String s2) {
        int[][] diff = new int[2][26]; // letter counts per parity: s1 adds, s2 subtracts
        for (int i = 0; i < s1.length(); i++) {
            diff[i % 2][s1.charAt(i) - 'a']++;
            diff[i % 2][s2.charAt(i) - 'a']--;
        }
        for (int[] row : diff) {
            for (int v : row) {
                if (v != 0) {
                    return false;
                }
            }
        }
        return true;
    }
}
