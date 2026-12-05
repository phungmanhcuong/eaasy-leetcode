class Solution {
    public String lastSubstring(String s) {
        int n = s.length();
        int i = 0; // the best start found so far
        int j = 1; // the challenger
        int k = 0; // s[i..i+k) == s[j..j+k)
        while (j + k < n) {
            char a = s.charAt(i + k);
            char b = s.charAt(j + k);
            if (a == b) {
                k++;
            } else if (a > b) {
                j = j + k + 1; // no start in [j, j + k] can beat the corresponding start in [i, i + k]
                k = 0;
            } else {
                i = Math.max(i + k + 1, j); // the same argument for i; never fall behind the challenger
                j = i + 1;
                k = 0;
            }
        }
        return s.substring(i);
    }
}
