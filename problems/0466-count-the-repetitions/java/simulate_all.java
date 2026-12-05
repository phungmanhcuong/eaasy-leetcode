class Solution {
    public int getMaxRepetitions(String s1, int n1, String s2, int n2) {
        int j = 0;
        int count = 0;
        for (int copy = 0; copy < n1; copy++) {
            for (int i = 0; i < s1.length(); i++) {
                if (s1.charAt(i) == s2.charAt(j) && ++j == s2.length()) {
                    j = 0;
                    count++; // one more s2 found as a subsequence
                }
            }
        }
        return count / n2;
    }
}
