class Solution {
    public int minimumTimeToInitialState(String word, int k) {
        int n = word.length();
        int[] z = new int[n]; // z[i]: length of the longest common prefix of word and word[i:]
        for (int i = 1, l = 0, r = 0; i < n; i++) {
            if (i < r) {
                z[i] = Math.min(r - i, z[i - l]); // reuse what we already know
            }
            while (i + z[i] < n && word.charAt(z[i]) == word.charAt(i + z[i])) {
                z[i]++;
            }
            if (i + z[i] > r) {
                l = i;
                r = i + z[i];
            }
        }
        int t = 1;
        while (t * k < n && z[t * k] < n - t * k) {
            t++; // the rest is not a full prefix yet
        }
        return t;
    }
}
