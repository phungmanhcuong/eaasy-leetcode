class Solution {
    public int numSplits(String s) {
        int n = s.length();
        int[] rightDistinct = new int[n + 1]; // rightDistinct[i]: different letters in s[i..]
        boolean[] seen = new boolean[26];
        for (int i = n - 1; i >= 0; i--) {
            int c = s.charAt(i) - 'a';
            rightDistinct[i] = rightDistinct[i + 1] + (seen[c] ? 0 : 1);
            seen[c] = true;
        }
        seen = new boolean[26];
        int leftDistinct = 0;
        int good = 0;
        for (int i = 0; i + 1 < n; i++) { // split after index i
            int c = s.charAt(i) - 'a';
            if (!seen[c]) {
                seen[c] = true;
                leftDistinct++;
            }
            if (leftDistinct == rightDistinct[i + 1]) {
                good++;
            }
        }
        return good;
    }
}
