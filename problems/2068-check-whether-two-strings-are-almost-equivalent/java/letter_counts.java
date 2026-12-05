class Solution {
    public boolean checkAlmostEquivalent(String word1, String word2) {
        int[] diff = new int[26]; // count in word1 minus count in word2
        for (char c : word1.toCharArray()) {
            diff[c - 'a']++;
        }
        for (char c : word2.toCharArray()) {
            diff[c - 'a']--;
        }
        for (int d : diff) {
            if (Math.abs(d) > 3) {
                return false;
            }
        }
        return true;
    }
}
