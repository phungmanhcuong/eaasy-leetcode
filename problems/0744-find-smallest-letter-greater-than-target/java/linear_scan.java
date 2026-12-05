class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        for (char c : letters) {
            if (c > target) {
                return c; // sorted: the first greater letter is the smallest greater letter
            }
        }
        return letters[0];
    }
}
