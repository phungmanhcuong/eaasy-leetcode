class Solution {
    public int[] divisibilityArray(String word, int m) {
        int[] res = new int[word.length()];
        long rem = 0; // the prefix's remainder mod m (the prefix itself can be huge)
        for (int i = 0; i < word.length(); i++) {
            rem = (rem * 10 + (word.charAt(i) - '0')) % m;
            res[i] = rem == 0 ? 1 : 0;
        }
        return res;
    }
}
