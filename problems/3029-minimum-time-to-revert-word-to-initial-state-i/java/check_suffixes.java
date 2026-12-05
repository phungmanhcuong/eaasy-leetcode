class Solution {
    public int minimumTimeToInitialState(String word, int k) {
        int n = word.length();
        int t = 1;
        while (t * k < n && !word.startsWith(word.substring(t * k))) {
            t++; // what is left must be the start of the word
        }
        return t;
    }
}
