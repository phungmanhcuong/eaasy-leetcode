class Solution {
    public int addMinimum(String word) {
        int blocks = 1;
        for (int i = 1; i < word.length(); i++) {
            if (word.charAt(i) <= word.charAt(i - 1)) {
                blocks++; // this letter cannot continue the current "abc"
            }
        }
        return 3 * blocks - word.length(); // fill every block up to "abc"
    }
}
